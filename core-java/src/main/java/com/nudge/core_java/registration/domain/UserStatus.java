package com.nudge.core_java.registration.domain;

/**
 * Where a user is in their onboarding process.
 *
 * <p>A user is created as {@code PENDING_BANK_LINK} in step 1 of registration. They become
 * {@code ACTIVE} once the client has linked a bank account in step 2.
 */
public enum UserStatus {
    PENDING_BANK_LINK,
    ACTIVE
}
