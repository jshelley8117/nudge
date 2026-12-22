package com.nudge.core_java.registration.adapter.out.persistence;

import java.util.UUID;

import com.nudge.core_java.registration.application.statemachine.RegistrationState;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA entity: the saved state of one registration request, in the {@code registration_requests} table.
 *
 * <p>The request ID is the primary key, so a duplicate request maps to the same row. {@code state}
 * is stored as text so the table stays readable.
 */
@Entity
@Table(name = "registration_requests")
public class RegistrationRequestEntity {

    @Id
    @Column(name = "request_id", nullable = false, updatable = false)
    private String requestId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RegistrationState state;

    @Column(nullable = false)
    private String email;

    @Column(name = "user_id")
    private UUID userId;

    /** Only the hash of the registration secret is stored, never the secret itself. */
    @Column(name = "registration_secret_hash")
    private String registrationSecretHash;

    protected RegistrationRequestEntity() {
    }

    public RegistrationRequestEntity(String requestId, RegistrationState state, String email,
            UUID userId, String registrationSecretHash) {
        this.requestId = requestId;
        this.state = state;
        this.email = email;
        this.userId = userId;
        this.registrationSecretHash = registrationSecretHash;
    }

    public String getRequestId() {
        return requestId;
    }

    public RegistrationState getState() {
        return state;
    }

    public String getEmail() {
        return email;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getRegistrationSecretHash() {
        return registrationSecretHash;
    }
}
