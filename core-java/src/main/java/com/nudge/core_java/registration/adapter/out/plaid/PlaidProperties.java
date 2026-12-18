package com.nudge.core_java.registration.adapter.out.plaid;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Plaid settings bound from the {@code nudge.plaid.*} configuration keys.
 *
 * <p>Supply {@code clientId} and {@code secret} through environment variables (for example
 * {@code NUDGE_PLAID_SECRET}). Never commit a real value to {@code application.yaml}.
 *
 * <p>{@code environment} selects the Plaid host: {@code production} uses the live API, and anything
 * else uses sandbox. {@code webhookUrl} is optional; when blank, no webhook is requested.
 */
@ConfigurationProperties(prefix = "nudge.plaid")
public record PlaidProperties(
        String clientId,
        String secret,
        String environment,
        String clientName,
        List<String> products,
        List<String> countryCodes,
        String language,
        String webhookUrl) {
}
