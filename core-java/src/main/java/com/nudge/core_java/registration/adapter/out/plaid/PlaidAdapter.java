package com.nudge.core_java.registration.adapter.out.plaid;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.nudge.core_java.registration.application.port.out.PlaidPort;
import com.nudge.core_java.registration.domain.PlaidVerificationResult;

/**
 * Adapter that implements {@link PlaidPort} by calling Plaid's REST API with Spring's RestClient.
 *
 * <p>This is the only class in the registration module that knows about Plaid. Swapping Plaid for
 * another provider means changing this file, not the application logic.
 *
 * <p>There is no Plaid SDK. Requests and responses are plain maps with Plaid's snake_case keys, so
 * the code matches Plaid's documentation one-to-one.
 */
@Component
public class PlaidAdapter implements PlaidPort {

    private final PlaidProperties properties;

    public PlaidAdapter(PlaidProperties properties) {
        this.properties = properties;
    }

    /**
     * TODO: POST to /link/token/create. Send client_id and secret in the body, plus client_name,
     * user.client_user_id, products, country_codes and language. Return the link_token field.
     */
    @Override
    public String createLinkToken(UUID clientUserId) {
        throw new UnsupportedOperationException("TODO: implement PlaidAdapter.createLinkToken");
    }

    /**
     * TODO: POST to /item/public_token/exchange with client_id, secret and public_token.
     * Return the item_id and access_token from the response.
     */
    @Override
    public PlaidVerificationResult exchangePublicToken(String plaidPublicToken) {
        throw new UnsupportedOperationException("TODO: implement PlaidAdapter.exchangePublicToken");
    }
}
