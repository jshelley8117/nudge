package com.nudge.core_java.registration.api;

/**
 * Input to the registration use case: everything the caller must supply to start a registration.
 *
 * <p>A record is a small immutable data carrier. Java generates the constructor, getters and
 * equals/hashCode for us. {@code requestId} is supplied by the client and lets us detect retries
 * of the same request so we never create a user twice.
 */
public record RegisterUserCommand(String requestId, String email) {
}
