package com.nudge.core_java.registration.application.statemachine;

import java.util.UUID;

/**
 * Snapshot of one registration run: the input plus everything learned so far.
 *
 * <p>This is a record, so it is immutable. Each step returns a new copy with the change applied
 * (for example {@link #withState}) rather than editing the old one. That makes it easy to save after
 * every step and resume from the last saved state.
 *
 * <p>{@code userId} is generated up front, before any step runs, so Plaid and the database use the
 * same ID. {@code registrationSecretHash} is a hash, never the plaintext secret. {@code linkToken} is
 * a short-lived credential for the client; it is kept in memory and is not written to the request store.
 */
public record RegistrationContext(
        String requestId,
        String email,
        UUID userId,
        String registrationSecretHash,
        String linkToken,
        RegistrationState state) {

    /** TODO: build the starting context, in state RECEIVED with no link token yet. */
    public static RegistrationContext received(
            String requestId, String email, UUID userId, String registrationSecretHash) {
        throw new UnsupportedOperationException("TODO: implement RegistrationContext.received");
    }

    /** TODO: return a copy of this context with the new state (records are immutable). */
    public RegistrationContext withState(RegistrationState next) {
        throw new UnsupportedOperationException("TODO: implement RegistrationContext.withState");
    }

    /** TODO: return a copy of this context with the link token set. */
    public RegistrationContext withLinkToken(String token) {
        throw new UnsupportedOperationException("TODO: implement RegistrationContext.withLinkToken");
    }
}
