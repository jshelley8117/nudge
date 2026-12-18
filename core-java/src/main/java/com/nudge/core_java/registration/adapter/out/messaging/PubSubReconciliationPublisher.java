package com.nudge.core_java.registration.adapter.out.messaging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import com.nudge.core_java.registration.application.port.out.ReconciliationPublisherPort;
import com.nudge.core_java.registration.application.statemachine.RegistrationContext;

/**
 * Adapter that implements {@link ReconciliationPublisherPort} by publishing to a GCP Pub/Sub topic.
 *
 * <p>Pub/Sub is off the hot path. It is only used to retry registrations that failed to write to the
 * database. The topic name comes from {@code nudge.registration.reconciliation.topic}.
 */
@Component
public class PubSubReconciliationPublisher implements ReconciliationPublisherPort {

    private final PubSubTemplate pubSubTemplate;
    private final String topic;

    public PubSubReconciliationPublisher(
            PubSubTemplate pubSubTemplate,
            @Value("${nudge.registration.reconciliation.topic:registration-reconciliation}") String topic) {
        this.pubSubTemplate = pubSubTemplate;
        this.topic = topic;
    }

    /**
     * Builds the reconciliation message from the context. The link token is intentionally not copied
     * (see {@link RegistrationReconciliationMessage}).
     *
     * TODO: serialise the message and send it with {@code pubSubTemplate} to {@code topic}.
     */
    @Override
    public void publish(RegistrationContext context) {
        RegistrationReconciliationMessage message = new RegistrationReconciliationMessage(
                context.requestId(),
                context.state(),
                context.email(),
                context.userId(),
                context.registrationSecretHash());
        throw new UnsupportedOperationException("TODO: send message to topic " + topic);
    }
}
