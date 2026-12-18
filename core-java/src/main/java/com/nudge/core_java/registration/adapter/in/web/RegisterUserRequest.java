package com.nudge.core_java.registration.adapter.in.web;

import com.nudge.core_java.registration.api.RegisterUserCommand;

/**
 * JSON body of {@code POST /api/registrations}, as sent by the client.
 *
 * <p>Spring turns the JSON into this record. {@link #toCommand()} converts it to the
 * {@link RegisterUserCommand} the use case expects, so the web format and the use case input can
 * change independently.
 */
public record RegisterUserRequest(String requestId, String email) {

    public RegisterUserCommand toCommand() {
        return new RegisterUserCommand(requestId, email);
    }
}
