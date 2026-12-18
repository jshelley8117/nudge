package com.nudge.core_java.registration.adapter.in.web;

/**
 * JSON body of {@code POST /api/registrations/{userId}/bank-link}, sent after Plaid Link finishes.
 *
 * <p>{@code publicToken} is the short-lived token that Plaid Link hands to the client on success.
 * The server exchanges it for a long-lived access token. The registration secret goes in a header,
 * not in this body.
 */
public record LinkBankAccountRequest(String publicToken) {
}
