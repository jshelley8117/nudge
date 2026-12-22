package com.nudge.core_java.registration.api;

import java.util.UUID;

/**
 * Input to the bank-link use case: the step 2 request from the client.
 *
 * <p>{@code publicToken} is produced by Plaid Link in the client after the user connects a bank.
 * {@code registrationSecret} proves the caller is the one who started registration.
 */
public record LinkBankAccountCommand(UUID userId, String registrationSecret, String publicToken) {
}
