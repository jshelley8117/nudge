package com.nudge.core_java.registration.application.port.out;

import java.util.Optional;
import java.util.UUID;

import com.nudge.core_java.registration.domain.Email;
import com.nudge.core_java.registration.domain.PlaidVerificationResult;
import com.nudge.core_java.registration.domain.User;

/**
 * Outbound port for persisting users.
 *
 * <p>Implemented by {@code UserPersistenceAdapter}, which talks to Cloud SQL through Spring Data JPA.
 */
public interface UserRepositoryPort {

    boolean existsByEmail(Email email);

    Optional<User> findById(UUID id);

    /** Inserts a new user. Used by step 1 to create the user in {@code PENDING_BANK_LINK}. */
    User save(User user);

    /** Step 2: stores the Plaid item ID and the encrypted access token, and marks the user ACTIVE. */
    void activate(UUID userId, PlaidVerificationResult result);
}
