package com.nudge.core_java.registration.domain;

/**
 * Business error: the user has already linked a bank account, so linking again is not allowed.
 *
 * <p>Extends {@link RuntimeException}, which is unchecked, so it propagates without being declared
 * on every method.
 */
public class UserAlreadyActiveException extends RuntimeException {

    public UserAlreadyActiveException() {
        super("A bank account is already linked to this user");
    }
}
