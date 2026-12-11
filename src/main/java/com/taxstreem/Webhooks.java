package com.taxstreem;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Checking that a webhook delivery came from TaxStreem. */
public final class Webhooks {
    private Webhooks() {}

    /**
     * True when signature (the X-Webhook-Signature header) is the HMAC-SHA512, in hex, of the raw request body keyed
     * with your webhook secret. Pass the body exactly as received, before any JSON parsing.
     */
    public static boolean verify(byte[] rawBody, String signature, String secret) {
        if (rawBody == null || signature == null || signature.isBlank() || secret == null || secret.isEmpty()) return false;
        try {
            byte[] given = HexFormat.of().parseHex(signature.trim().toLowerCase());
            Mac mac = Mac.getInstance("HmacSHA512");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA512"));
            return MessageDigest.isEqual(given, mac.doFinal(rawBody));
        } catch (IllegalArgumentException e) {
            return false;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /** The same, for a body you hold as text (UTF-8). */
    public static boolean verify(String rawBody, String signature, String secret) {
        return rawBody != null && verify(rawBody.getBytes(StandardCharsets.UTF_8), signature, secret);
    }
}
