package com.nudge.core_java.registration.domain;

import java.util.UUID;

/**
 * Domain entity for a registered user. Pure Java: no Spring, JPA or GCP annotations belong here.
 *
 * <p>The database representation is a separate class, {@code UserEntity}, in the persistence adapter.
 * Keeping them apart stops database concerns from leaking into the domain.
 *
 * <p>{@code registrationSecretHash} is a hash, never the secret itself. See {@link RegistrationSecret}.
 */
public record User(UUID id, Email email, UserStatus status, String registrationSecretHash) {
}
