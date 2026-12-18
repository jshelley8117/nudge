package com.nudge.core_java.registration.adapter.out.persistence;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Encrypts Plaid access tokens before they are written to the database, and decrypts them when read.
 *
 * <p>An access token lets its holder read the user's bank data, so it must never be stored in plain
 * text. This class uses AES-GCM, which both encrypts and detects tampering.
 *
 * <p>Each encryption uses a fresh random 12-byte IV (initialisation vector). The IV is stored in front
 * of the ciphertext, so the same token encrypts differently every time. The key comes from configuration
 * and must be a base64-encoded 256-bit value.
 */
@Component
public class AccessTokenCipher {

    private final String base64Key;

    /** TODO: decode the base64 key and check it is 32 bytes. Fail fast here if it is missing or wrong. */
    public AccessTokenCipher(@Value("${nudge.registration.access-token-key:}") String base64Key) {
        this.base64Key = base64Key;
    }

    /** TODO: AES-GCM encrypt. Use a new random 12-byte IV and prepend it to the ciphertext, then base64 the result. */
    public String encrypt(String plaintext) {
        throw new UnsupportedOperationException("TODO: implement AccessTokenCipher.encrypt");
    }

    /** TODO: reverse of encrypt. Split off the IV, then AES-GCM decrypt the rest. */
    public String decrypt(String encoded) {
        throw new UnsupportedOperationException("TODO: implement AccessTokenCipher.decrypt");
    }
}
