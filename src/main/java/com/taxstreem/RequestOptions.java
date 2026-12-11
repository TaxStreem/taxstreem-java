package com.taxstreem;

import java.util.LinkedHashMap;
import java.util.Map;

/** Options for one call: your idempotency key, and extra query parameters. */
public final class RequestOptions {
    private String idempotencyKey;
    private final Map<String, Object> query = new LinkedHashMap<>();

    public static RequestOptions create() { return new RequestOptions(); }

    /** Sent as the Idempotency-Key header where the endpoint takes one. Reuse it only to retry the same call. */
    public static RequestOptions idempotencyKey(String key) { return new RequestOptions().withIdempotencyKey(key); }

    public RequestOptions withIdempotencyKey(String key) { this.idempotencyKey = key; return this; }

    public RequestOptions withQuery(String name, Object value) { this.query.put(name, value); return this; }

    public String getIdempotencyKey() { return idempotencyKey; }

    public Map<String, Object> getQuery() { return query; }
}
