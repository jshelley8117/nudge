package com.nudge.core_java.registration.domain;

/**
 * Result of exchanging a Plaid public token for a long-lived access token.
 *
 * <p>The {@code accessToken} gives ongoing access to the user's bank data. It is only used in the
 * bank-link step, where the persistence adapter encrypts it before it is written. Never put this
 * object in a {@code RegistrationContext} or a reconciliation message, because those go to Pub/Sub.
 */
public record PlaidVerificationResult(String itemId, String accessToken) {
}
