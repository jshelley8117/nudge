package com.nudge.core_java.registration.application.port.out;

import java.util.Optional;

import com.nudge.core_java.registration.application.statemachine.RegistrationContext;

/**
 * Outbound port for storing the state of each registration request.
 *
 * <p>Two jobs: save a snapshot after each step so a run can resume, and look up a request by its ID
 * so retries and redelivered messages are recognised as duplicates.
 */
public interface RegistrationRequestStorePort {

    Optional<RegistrationContext> findByRequestId(String requestId);

    void save(RegistrationContext context);
}
