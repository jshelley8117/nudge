package com.nudge.core_java.registration.adapter.out.messaging;

import java.util.UUID;

import com.nudge.core_java.registration.application.statemachine.RegistrationState;

/**
 * The payload published to Pub/Sub when a registration needs reconciliation.
 *
 * <p>It carries the request ID, the last state that was reached, and the fields needed to resume the
 * run, so the subscriber can pick up from the step that failed.
 *
 * <p>It deliberately leaves out the Plaid link token. The link token is short-lived and time-sensitive,
 * and reconciliation doesn't need it. Keeping it out of Pub/Sub also means a leaked message can't be
 * used to act on a user's link session.
 */
public record RegistrationReconciliationMessage(
        String requestId,
        RegistrationState lastState,
        String email,
        UUID userId,
        String registrationSecretHash) {
}
