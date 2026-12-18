package com.nudge.core_java.registration.adapter.out.persistence;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.nudge.core_java.registration.domain.UserStatus;

/**
 * JPA entity: the database row for a user in the {@code users} table.
 *
 * <p>JPA needs a no-argument constructor, so one is provided. It is {@code protected} so only JPA
 * uses it. This class is separate from the domain {@code User} record, and {@code UserMapper}
 * converts between the two.
 */
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;

    @Column(name = "registration_secret_hash", nullable = false)
    private String registrationSecretHash;

    @Column(name = "plaid_item_id")
    private String plaidItemId;

    /** Encrypted by {@code AccessTokenCipher}. Never the plain token. */
    @Column(name = "plaid_access_token_encrypted")
    private String plaidAccessTokenEncrypted;

    protected UserEntity() {
    }

    public UserEntity(UUID id, String email, UserStatus status, String registrationSecretHash) {
        this.id = id;
        this.email = email;
        this.status = status;
        this.registrationSecretHash = registrationSecretHash;
    }

    /** Step 2: records the Plaid item and the encrypted access token, and marks the user ACTIVE. */
    public void activate(String plaidItemId, String plaidAccessTokenEncrypted) {
        throw new UnsupportedOperationException("TODO: implement UserEntity.activate");
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public UserStatus getStatus() {
        return status;
    }

    public String getRegistrationSecretHash() {
        return registrationSecretHash;
    }
}
