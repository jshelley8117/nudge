package com.nudge.core_java.registration.api;

/**
 * Inbound port for step 2 of registration: exchanging the Plaid public token and activating the user.
 *
 * <p>This is a separate use case from {@link RegisterUserUseCase}. It is a new HTTP request that
 * arrives after the client finishes Plaid Link, so it has no state machine of its own.
 */
public interface LinkBankAccountUseCase {

    void linkBankAccount(LinkBankAccountCommand command);
}
