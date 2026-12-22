package com.nudge.core_java.registration.application.port.out;

import java.util.UUID;

import com.nudge.core_java.registration.domain.PlaidVerificationResult;

/**
 * Outbound port for calling Plaid.
 *
 * <p>The application depends on this interface. {@code PlaidAdapter} implements it by calling Plaid's
 * API, which keeps the registration logic testable without a live Plaid connection.
 */
public interface PlaidPort {

    /** Step 1: asks Plaid for a link token that opens Plaid Link for this user. */
    String createLinkToken(UUID clientUserId);

    /** Step 2: trades the public token from Plaid Link for a long-lived access token. */
    PlaidVerificationResult exchangePublicToken(String plaidPublicToken);
}
