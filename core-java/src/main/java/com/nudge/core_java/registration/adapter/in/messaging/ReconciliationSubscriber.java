package com.nudge.core_java.registration.adapter.in.messaging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import com.nudge.core_java.registration.adapter.out.messaging.RegistrationReconciliationMessage;
import com.nudge.core_java.registration.application.statemachine.RegistrationStateMachine;

/**
 * Inbound adapter: listens on the reconciliation subscription and resumes failed registrations.
 *
 * <p>Ack/nack rules: acknowledge the message when the run finishes, and nack it when the run fails
 * so Pub/Sub redelivers it. The subscription name comes from
 * {@code nudge.registration.reconciliation.subscription}.
 */
@Component
public class ReconciliationSubscriber {

    private final PubSubTemplate pubSubTemplate;
    private final RegistrationStateMachine stateMachine;
    private final String subscription;

    public ReconciliationSubscriber(
            PubSubTemplate pubSubTemplate,
            RegistrationStateMachine stateMachine,
            @Value("${nudge.registration.reconciliation.subscription:registration-reconciliation-sub}")
            String subscription) {
        this.pubSubTemplate = pubSubTemplate;
        this.stateMachine = stateMachine;
        this.subscription = subscription;
    }

    public void subscribe() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    void handle(RegistrationReconciliationMessage message) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
