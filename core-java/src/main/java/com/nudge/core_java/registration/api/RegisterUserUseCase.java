package com.nudge.core_java.registration.api;

/**
 * Inbound port: the single entry point into the registration use case.
 *
 * <p>In hexagonal architecture an "inbound port" is an interface that the outside world (here, the
 * HTTP controller) calls to drive the application. Callers depend on this interface rather than on
 * {@code RegistrationService}, so the implementation can change without touching the web layer.
 */
public interface RegisterUserUseCase {

    RegisterUserResult register(RegisterUserCommand command);
}
