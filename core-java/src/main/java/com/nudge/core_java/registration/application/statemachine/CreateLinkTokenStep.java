package com.nudge.core_java.registration.application.statemachine;

import com.nudge.core_java.registration.application.port.out.PlaidPort;

/**
 * First step: asks Plaid for a link token, moving the run from RECEIVED to LINK_TOKEN_CREATED.
 *
 * <p>The link token is what the client uses to open Plaid Link. Plaid is called before the user is
 * written, so a Plaid failure leaves no half-created user behind.
 */
public class CreateLinkTokenStep implements RegistrationStep {

    private final PlaidPort plaidPort;

    public CreateLinkTokenStep(PlaidPort plaidPort) {
        this.plaidPort = plaidPort;
    }

    @Override
    public RegistrationState from() {
        return RegistrationState.RECEIVED;
    }

    @Override
    public RegistrationState to() {
        return RegistrationState.LINK_TOKEN_CREATED;
    }

    @Override
    public RegistrationContext execute(RegistrationContext context) {
        // TODO: call plaidPort.createLinkToken(context.userId()) and return the context with the token and the new state.
        throw new UnsupportedOperationException("TODO: implement CreateLinkTokenStep.execute");
    }
}
