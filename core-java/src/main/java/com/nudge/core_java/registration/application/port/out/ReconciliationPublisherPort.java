package com.nudge.core_java.registration.application.port.out;

import com.nudge.core_java.registration.application.statemachine.RegistrationContext;

/**
 * Outbound port for sending a failed registration to the reconciliation queue.
 *
 * <p>Used only when a database write fails with a transient error. The message carries enough state
 * for the reconciliation subscriber to resume the flow at the step that failed.
 */
public interface ReconciliationPublisherPort {

    void publish(RegistrationContext context);
}
