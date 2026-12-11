package com.taxstreem;

import com.fasterxml.jackson.databind.ObjectMapper;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Seals a tax portal login with your shared secret (Settings, Security in the developer portal) for the
 * encryptedPayload of a filing request: AES-256-GCM, key SHA-256(sharedSecret), a random 12-byte IV, the shared secret
 * as additional data, returned as Base64(IV + ciphertext + 16-byte tag).
 */
public final class Seal {
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final SecureRandom RANDOM = new SecureRandom();

    private Seal() {}

    /** Seals an NRS login {"email", "password"} or a LIRS login {"payerId", "password"} (a Map or any object). */
    public static String login(String sharedSecret, Object login) {
        if (sharedSecret == null || sharedSecret.isEmpty()) {
            throw new IllegalArgumentException("Sealing a login needs your shared secret.");
        }
        try {
            byte[] secret = sharedSecret.getBytes(StandardCharsets.UTF_8);
            byte[] key = MessageDigest.getInstance("SHA-256").digest(secret);
            byte[] iv = new byte[12];
            RANDOM.nextBytes(iv);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
            cipher.updateAAD(secret);
            byte[] sealed = cipher.doFinal(JSON.writeValueAsBytes(login));
            byte[] out = new byte[iv.length + sealed.length];
            System.arraycopy(iv, 0, out, 0, iv.length);
            System.arraycopy(sealed, 0, out, iv.length, sealed.length);
            return Base64.getEncoder().encodeToString(out);
        } catch (Exception e) {
            throw new IllegalStateException("The login could not be sealed: " + e.getMessage(), e);
        }
    }
}
