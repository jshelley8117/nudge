package com.nudge.core_java.registration.domain;

/**
 * Business error: a registration with this request ID has already been processed.
 *
 * <p>The client sends a request ID so that a retry of the same request is detected, and a second
 * user is never created by accident.
 */
public class DuplicateRegistrationRequestException extends RuntimeException {

    public DuplicateRegistrationRequestException() {
        super("This registration request has already been processed");
    }
}
