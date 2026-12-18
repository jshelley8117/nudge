package com.nudge.core_java.registration.domain;

/**
 * Business error: a user with this email is already registered.
 *
 * <p>Extends {@link RuntimeException}, which is unchecked, so it can propagate without being declared
 * on every method. It is a business error, so it is returned to the client and never sent to
 * reconciliation.
 */
public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException() {
        super("A user with this email already exists");
    }
}
