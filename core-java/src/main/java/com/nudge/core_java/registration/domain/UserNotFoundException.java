package com.nudge.core_java.registration.domain;

/**
 * Business error: no user matches the ID, or the registration secret is wrong.
 *
 * <p>Both cases return the same error on purpose. Telling them apart would let an attacker check
 * which user IDs exist.
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException() {
        super("User not found");
    }
}
