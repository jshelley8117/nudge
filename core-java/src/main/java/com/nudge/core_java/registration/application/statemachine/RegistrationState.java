package com.nudge.core_java.registration.application.statemachine;

/**
 * The stages a registration run moves through, in order.
 *
 * <p>A run is saved with its current state so it can resume after a failure. COMPLETED and FAILED
 * are terminal states.
 */
public enum RegistrationState {
    RECEIVED,
    LINK_TOKEN_CREATED,
    COMPLETED,
    FAILED,
}
