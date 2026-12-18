package com.nudge.core_java.registration.api;

import java.util.UUID;

/**
 * Output of step 1 of registration: what the client needs to start bank linking.
 *
 * <p>{@code linkToken} opens Plaid Link in the client. {@code registrationSecret} is returned once and
 * must be sent back with the bank-link request. The server keeps only its hash.
 */
public record RegisterUserResult(UUID userId, String linkToken, String registrationSecret) {
}
