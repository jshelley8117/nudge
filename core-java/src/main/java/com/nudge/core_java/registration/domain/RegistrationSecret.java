package com.nudge.core_java.registration.domain;

import java.util.HexFormat;

/**
 * A one-time secret that proves the caller who registered is the caller who links the bank account.
 *
 * <p>A user ID is not a credential, because it can appear in logs or URLs. So step 1 returns a random
 * secret to the client, and step 2 must send it back. We only store a SHA-256 hash of the secret,
 * so a database leak does not reveal usable secrets. The secret is random and long, so a fast hash
 * is enough here: it does not need a slow password hash such as bcrypt.
 */
public final class RegistrationSecret {

    private RegistrationSecret() {
    }

    /** TODO: create 32 random bytes with SecureRandom and encode them as URL-safe base64. */
    public static String generate() {
        throw new UnsupportedOperationException("TODO: implement RegistrationSecret.generate");
    }

    /** TODO: return the hex-encoded SHA-256 hash of the secret (MessageDigest + HexFormat). */
    public static String hash(String secret) {
        throw new UnsupportedOperationException("TODO: implement RegistrationSecret.hash");
    }

    /** TODO: hash the presented secret and compare it with storedHash using MessageDigest.isEqual. */
    public static boolean matches(String presentedSecret, String storedHash) {
        throw new UnsupportedOperationException("TODO: implement RegistrationSecret.matches");
    }
}
