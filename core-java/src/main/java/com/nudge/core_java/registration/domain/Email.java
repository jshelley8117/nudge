package com.nudge.core_java.registration.domain;

/**
 * Value object for an email address.
 *
 * <p>A value object is defined by its value rather than an identity, and is immutable. The compact
 * constructor below runs before the fields are assigned, so an invalid {@code Email} can never exist.
 */
public record Email(String value) {

    public Email {
        if (value == null || value.isBlank() || !value.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }
    }
}
