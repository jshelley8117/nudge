package com.nudge.core_java.registration.application.service;

import com.nudge.core_java.registration.api.RegisterUserCommand;
import com.nudge.core_java.registration.api.RegisterUserResult;
import com.nudge.core_java.registration.api.RegisterUserUseCase;
import com.nudge.core_java.registration.application.port.out.RegistrationRequestStorePort;
import com.nudge.core_java.registration.application.port.out.UserRepositoryPort;
import com.nudge.core_java.registration.application.statemachine.RegistrationStateMachine;

/**
 * Implements step 1 of registration: checks for duplicates, then runs the state machine.
 *
 * <p>The user ID and the registration secret are created here, before any step runs. The plaintext
 * secret goes back to the client once. Only its hash is kept in the context and the database.
 *
 * <p>Reconciliation via Pub/Sub is not wired in yet. A failed run currently surfaces as an error to
 * the client.
 */
public class RegistrationService implements RegisterUserUseCase {

    private final RegistrationStateMachine stateMachine;
    private final RegistrationRequestStorePort requestStore;
    private final UserRepositoryPort userRepository;

    public RegistrationService(
            RegistrationStateMachine stateMachine,
            RegistrationRequestStorePort requestStore,
            UserRepositoryPort userRepository) {
        this.stateMachine = stateMachine;
        this.requestStore = requestStore;
        this.userRepository = userRepository;
    }

    @Override
    public RegisterUserResult register(RegisterUserCommand command) {
        // TODO: step 1 of registration. Suggested order:
        //   1. Reject a repeated requestId (requestStore.findByRequestId) with DuplicateRegistrationRequestException.
        //   2. Reject an email that already exists (userRepository.existsByEmail) with UserAlreadyExistsException.
        //   3. Generate the userId (UUID) and the registration secret, then build the starting RegistrationContext.
        //   4. Run the state machine, save the finished context, and return the userId, linkToken and secret.
        throw new UnsupportedOperationException("TODO: implement RegistrationService.register");
    }
}
