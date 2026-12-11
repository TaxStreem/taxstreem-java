package com.taxstreem.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import com.taxstreem.RequestOptions;
import com.taxstreem.TaxStreemException;
import com.taxstreem.Taxstreem;
import com.taxstreem.Webhooks;
import com.taxstreem.api.Operations;
import com.taxstreem.dto.TaxStreemConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;

import static org.junit.jupiter.api.Assertions.*;

/** The generated product methods against a real HTTP server on this machine. */
class ProductsTest {
    record Seen(String method, String path, String query, String key, String idem, String contentType, String body) {}

    private HttpServer server;
    private final List<Seen> seen = new ArrayList<>();
    private final ConcurrentLinkedDeque<Object[]> answers = new ConcurrentLinkedDeque<>();
    private Taxstreem taxstreem;

    @BeforeEach
    void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", ex -> {
            byte[] body = ex.getRequestBody().readAllBytes();
            synchronized (seen) {
                seen.add(new Seen(ex.getRequestMethod(), ex.getRequestURI().getRawPath(), ex.getRequestURI().getRawQuery(),
                        ex.getRequestHeaders().getFirst("x-api-key"), ex.getRequestHeaders().getFirst("Idempotency-Key"),
                        ex.getRequestHeaders().getFirst("Content-Type"), new String(body, StandardCharsets.UTF_8)));
            }
            Object[] a = answers.size() > 1 ? answers.pollFirst() : answers.peekFirst();
            byte[] out = new ObjectMapper().writeValueAsBytes(a[1]);
            ex.sendResponseHeaders((Integer) a[0], out.length);
            ex.getResponseBody().write(out);
            ex.close();
        });
        server.start();
        TaxStreemRuntime runtime = new TaxStreemRuntime("txsm_test_key", "http://127.0.0.1:" + server.getAddress().getPort(), 2, Duration.ofSeconds(5));
        runtime.setBaseDelayMs(1);
        taxstreem = new Taxstreem(new TaxStreemConfig("txsm_test_key", "shared-secret-for-tests"), runtime);
    }

    @AfterEach
    void stop() { server.stop(0); }

    private void answer(int status, Object body) { answers.addLast(new Object[]{status, body}); }

    private static Map<String, Object> ok() { return Map.of("status", "success", "data", Map.of("companyName", "Sandbox Company Limited")); }

    @Test
    void getWithAPathValue() {
        answer(200, ok());
        Map<String, Object> r = taxstreem.flux().validateRc("RC 38931");
        assertEquals("Sandbox Company Limited", ((Map<?, ?>) r.get("data")).get("companyName"));
        Seen s = seen.get(0);
        assertEquals("GET", s.method());
        assertEquals("/v1/flux/validate/rc/RC%2038931", s.path());
        assertEquals("txsm_test_key", s.key());
        assertEquals("", s.body());
    }

    @Test
    void bodyAsJsonAndQueryOnTheAddress() throws Exception {
        answer(200, ok());
        taxstreem.numen().citCompute(Map.of("taxYear", 2026));
        Seen s = seen.get(0);
        assertEquals("POST", s.method());
        assertEquals("/v1/numen/cit/compute", s.path());
        assertEquals(2026, new ObjectMapper().readTree(s.body()).get("taxYear").asInt());
        assertEquals("application/json", s.contentType());
        Map<String, Object> q = new LinkedHashMap<>();
        q.put("low", true);
        q.put("limit", 5);
        q.put("itemId", null);
        taxstreem.countev().stockLevels("mer_1", q);
        assertEquals("low=true&limit=5", seen.get(1).query());
        taxstreem.countev().listMerchants();
        assertNull(seen.get(2).query());
    }

    @Test
    void idempotencyKeyYoursOrANewOne() {
        answer(200, ok());
        taxstreem.countev().createMerchant(Map.of("name", "Acme"), RequestOptions.idempotencyKey("merchant-acme-1"));
        taxstreem.countev().createMerchant(Map.of("name", "Acme"));
        taxstreem.flux().validateRc("1");
        assertEquals("merchant-acme-1", seen.get(0).idem());
        assertTrue(seen.get(1).idem().matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}"));
        assertNull(seen.get(2).idem());
    }

    @Test
    void errorAnswer() {
        answer(400, Map.of("status", "error", "message", "Invalid request", "errors", List.of(Map.of("field", "taxYear", "message", "Required"))));
        TaxStreemException e = assertThrows(TaxStreemException.class, () -> taxstreem.numen().citCompute(Map.of()));
        assertEquals(400, e.getStatus());
        assertEquals("Invalid request", e.getMessage());
        assertEquals("taxYear", e.getErrors().get(0).get("field"));
        assertEquals(1, seen.size());
    }

    @Test
    void retriesOnlyWhereARepeatIsSafe() {
        answer(503, Map.of("message", "busy"));
        answer(200, ok());
        taxstreem.flux().validateRc("1");
        assertEquals(2, seen.size());

        answers.clear();
        answer(503, Map.of("message", "busy"));
        answer(200, ok());
        taxstreem.countev().createMerchant(Map.of("name", "A"));
        assertEquals(4, seen.size());
        assertEquals(seen.get(2).idem(), seen.get(3).idem());

        answers.clear();
        answer(503, Map.of("message", "busy"));
        answer(200, ok());
        assertThrows(TaxStreemException.class, () -> taxstreem.numen().citCompute(Map.of()));
        assertEquals(5, seen.size());
    }

    @Test
    void dailyCapIsNotRetried() {
        answer(429, Map.of("status", "error", "code", "DAILY_CAP_EXCEEDED", "message", "Daily consumption cap reached for this API key."));
        TaxStreemException e = assertThrows(TaxStreemException.class, () -> taxstreem.flux().validateRc("1"));
        assertEquals("DAILY_CAP_EXCEEDED", e.getCode());
        assertEquals(1, seen.size());
    }

    @Test
    void networkFailure() {
        TaxStreemRuntime nowhere = new TaxStreemRuntime("txsm_test_key", "http://127.0.0.1:1", 1, Duration.ofSeconds(2));
        nowhere.setBaseDelayMs(1);
        Taxstreem t = new Taxstreem(new TaxStreemConfig("txsm_test_key", "s"), nowhere);
        TaxStreemException e = assertThrows(TaxStreemException.class, () -> t.flux().validateRc("1"));
        assertEquals(0, e.getStatus());
        assertTrue(e.getMessage().startsWith("Could not reach TaxStreem"));
    }

    @Test
    void everyEndpointHasAMethod() throws Exception {
        assertTrue(Operations.ALL.size() >= 100);
        for (Operations.Operation o : Operations.ALL) {
            Object product = Taxstreem.class.getMethod(o.product()).invoke(taxstreem);
            boolean found = Arrays.stream(product.getClass().getMethods()).map(Method::getName).anyMatch(o.method()::equals);
            assertTrue(found, o.product() + "." + o.method());
        }
    }

    @Test
    void sealLoginOpensWithTheSharedSecret() throws Exception {
        byte[] raw = Base64.getDecoder().decode(taxstreem.sealLogin(Map.of("payerId", "C-0001234")));
        byte[] secret = "shared-secret-for-tests".getBytes(StandardCharsets.UTF_8);
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(Cipher.DECRYPT_MODE, new SecretKeySpec(MessageDigest.getInstance("SHA-256").digest(secret), "AES"), new GCMParameterSpec(128, raw, 0, 12));
        c.updateAAD(secret);
        String plain = new String(c.doFinal(raw, 12, raw.length - 12), StandardCharsets.UTF_8);
        assertEquals("{\"payerId\":\"C-0001234\"}", plain);
    }

    @Test
    void verifyWebhook() throws Exception {
        byte[] body = "{\"eventType\":\"developer.filing.completion\"}".getBytes(StandardCharsets.UTF_8);
        Mac mac = Mac.getInstance("HmacSHA512");
        mac.init(new SecretKeySpec("whsec".getBytes(StandardCharsets.UTF_8), "HmacSHA512"));
        String sig = HexFormat.of().formatHex(mac.doFinal(body));
        assertTrue(Taxstreem.verifyWebhook(body, sig, "whsec"));
        assertTrue(Webhooks.verify(new String(body, StandardCharsets.UTF_8), sig.toUpperCase(), "whsec"));
        assertFalse(Webhooks.verify(body, sig, "other"));
        assertFalse(Webhooks.verify(body, "zz", "whsec"));
        assertFalse(Webhooks.verify(body, null, "whsec"));
    }
}
