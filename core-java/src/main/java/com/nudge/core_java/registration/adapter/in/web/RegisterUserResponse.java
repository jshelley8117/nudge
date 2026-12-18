package com.nudge.core_java.registration.adapter.in.web;

import java.util.UUID;

import com.nudge.core_java.registration.api.RegisterUserResult;

/**
 * JSON body returned by {@code POST /api/registrations}.
 *
 * <p>{@code linkToken} starts the Plaid Link flow in the client. {@code registrationSecret} is shown
 * only once: the client must send it back in the {@code X-Registration-Secret} header when it links
 * the bank account. The server keeps only a hash of it.
 */
public record RegisterUserResponse(UUID userId, String linkToken, String registrationSecret) {

    public static RegisterUserResponse from(RegisterUserResult result) {
        return new RegisterUserResponse(result.userId(), result.linkToken(), result.registrationSecret());
    }
}
