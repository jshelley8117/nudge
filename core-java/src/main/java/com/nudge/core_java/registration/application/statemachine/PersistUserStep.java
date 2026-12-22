package com.nudge.core_java.registration.application.statemachine;

import com.nudge.core_java.registration.application.port.out.UserRepositoryPort;

/**
 * Second step: writes the new user to the database in {@code PENDING_BANK_LINK}, moving the run from
 * LINK_TOKEN_CREATED to COMPLETED.
 *
 * <p>The user row exists before bank linking starts, so the step 2 request has a user to find. If
 * this write fails with a transient error, the run should go to reconciliation. A duplicate email is
 * checked before the run starts, so it is not retried here.
 */
public class PersistUserStep implements RegistrationStep {

    private final UserRepositoryPort userRepository;

    public PersistUserStep(UserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public RegistrationState from() {
        return RegistrationState.LINK_TOKEN_CREATED;
    }

    @Override
    public RegistrationState to() {
        return RegistrationState.COMPLETED;
    }

    @Override
    public RegistrationContext execute(RegistrationContext context) {
        // TODO: save a new User in PENDING_BANK_LINK via userRepository, then return the context in the new state.
        throw new UnsupportedOperationException("TODO: implement PersistUserStep.execute");
    }
}
