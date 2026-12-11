package com.taxstreem.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.taxstreem.RequestOptions;
import com.taxstreem.TaxStreemException;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Calls one TaxStreem endpoint: used by the generated product classes (com.taxstreem.api). Calls that cannot do the
 * work twice (reads, and calls with an idempotency key or a filing id) are retried on network failures, 429 and 5xx;
 * a spent daily cap is not retried. Other calls are made once.
 */
public final class TaxStreemRuntime {
    /** The API's address for test (txsm_test_) and live (txsm_live_) keys alike. */
    public static final String DEFAULT_BASE_URL = "https://api.taxstreem.com";
    public static final String VERSION = "1.1.0";

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final Set<Integer> RETRY = Set.of(429, 500, 502, 503, 504);

    private final String apiKey;
    private final String baseUrl;
    private final int maxRetries;
    private final Duration timeout;
    private final HttpSender sender;
    private long baseDelayMs = 500;

    public TaxStreemRuntime(String apiKey) {
        this(apiKey, DEFAULT_BASE_URL, 2, Duration.ofSeconds(60));
    }

    public TaxStreemRuntime(String apiKey, String baseUrl, int maxRetries, Duration timeout) {
        this(apiKey, baseUrl, maxRetries, timeout, defaultSender());
    }

    /** Drops trailing slashes in one pass (a regular expression here can run slowly on a long run of slashes). */
    static String trimTrailingSlashes(String value) {
        int end = value.length();
        while (end > 0 && value.charAt(end - 1) == '/') end--;
        return value.substring(0, end);
    }

    TaxStreemRuntime(String apiKey, String baseUrl, int maxRetries, Duration timeout, HttpSender sender) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalArgumentException("An API key is needed (txsm_test_... or txsm_live_...).");
        }
        String b = baseUrl == null ? DEFAULT_BASE_URL : trimTrailingSlashes(baseUrl);
        this.apiKey = apiKey;
        this.baseUrl = b.endsWith("/v1") ? b.substring(0, b.length() - 3) : b;
        this.maxRetries = Math.max(0, maxRetries);
        this.timeout = timeout;
        this.sender = sender;
    }

    private static HttpSender defaultSender() {
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20)).build();
        return req -> client.send(req, HttpResponse.BodyHandlers.ofString());
    }

    /** For tests: the longest first wait between retries. */
    void setBaseDelayMs(long ms) { this.baseDelayMs = ms; }

    /** A path value, made safe for the address. */
    public static String encode(String value) {
        return URLEncoder.encode(String.valueOf(value), StandardCharsets.UTF_8).replace("+", "%20");
    }

    /**
     * Calls one endpoint and returns the API's answer as a Map ("status", "data", ...).
     *
     * @param idempotency "none", "optional" or "required": whether the endpoint takes an Idempotency-Key
     */
    public Map<String, Object> call(String method, String path, Map<String, ?> query, Object body,
                                    String idempotency, boolean retrySafe, RequestOptions options) {
        RequestOptions opts = options == null ? RequestOptions.create() : options;
        Map<String, Object> q = new LinkedHashMap<>();
        if (query != null) q.putAll(query);
        q.putAll(opts.getQuery());
        StringJoiner qs = new StringJoiner("&");
        q.forEach((k, v) -> { if (v != null) qs.add(encode(k) + "=" + encode(String.valueOf(v))); });
        URI uri = URI.create(baseUrl + path + (qs.length() > 0 ? "?" + qs : ""));

        String payload;
        try {
            payload = body == null ? null : JSON.writeValueAsString(body);
        } catch (IOException e) {
            throw new IllegalArgumentException("The body could not be sent as JSON: " + e.getMessage(), e);
        }
        HttpRequest.Builder b = HttpRequest.newBuilder(uri)
                .timeout(timeout)
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .header("User-Agent", "taxstreem-java/" + VERSION)
                .method(method, payload == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(payload));
        if (payload != null) b.header("Content-Type", "application/json");
        if (!"none".equals(idempotency)) {
            String key = opts.getIdempotencyKey();
            b.header("Idempotency-Key", key == null || key.isEmpty() ? UUID.randomUUID().toString() : key);
        }
        HttpRequest request = b.build();

        int attempts = retrySafe ? maxRetries + 1 : 1;
        TaxStreemException last = null;
        for (int attempt = 0; attempt < attempts; attempt++) {
            if (attempt > 0) pause(attempt);
            HttpResponse<String> res;
            try {
                res = sender.send(request);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new TaxStreemException("The call was interrupted.", 0, null, null, null, e);
            } catch (IOException e) {
                last = new TaxStreemException("Could not reach TaxStreem: " + e.getMessage(), 0, null, null, null, e);
                continue;
            }
            String text = res.body() == null ? "" : res.body();
            if (res.statusCode() >= 200 && res.statusCode() < 300) {
                if (text.isBlank()) return new LinkedHashMap<>();
                try {
                    return JSON.readValue(text, new TypeReference<Map<String, Object>>() {});
                } catch (IOException e) {
                    throw new TaxStreemException("The answer was not JSON.", res.statusCode(), null, null, text, e);
                }
            }
            last = error(res.statusCode(), text);
            if (!RETRY.contains(res.statusCode()) || "DAILY_CAP_EXCEEDED".equals(last.getCode())) throw last;
        }
        throw last != null ? last : new TaxStreemException("The call failed.", 0, null, null, null, null);
    }

    @SuppressWarnings("unchecked")
    private static TaxStreemException error(int status, String text) {
        String message = "TaxStreem answered " + status;
        String code = null;
        List<Map<String, Object>> errors = null;
        try {
            Map<String, Object> m = JSON.readValue(text, new TypeReference<Map<String, Object>>() {});
            if (m.get("message") instanceof String s && !s.isEmpty()) message = s;
            if (m.get("code") instanceof String c) code = c;
            if (m.get("errors") instanceof List<?> l) errors = (List<Map<String, Object>>) l;
        } catch (Exception ignored) {
            // not JSON: keep the status
        }
        return new TaxStreemException(message, status, code, errors, text, null);
    }

    /** Full jitter: a random wait up to 0.5 s, 1 s, 2 s... capped at 8 s. */
    private void pause(int attempt) {
        long limit = Math.min(8000, baseDelayMs << (attempt - 1));
        if (limit <= 0) return;
        try {
            Thread.sleep(ThreadLocalRandom.current().nextLong(limit + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
