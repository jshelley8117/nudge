package com.nudge.core_java.registration.adapter.out.persistence;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.nudge.core_java.registration.application.port.out.RegistrationRequestStorePort;
import com.nudge.core_java.registration.application.statemachine.RegistrationContext;

/**
 * Adapter that implements {@link RegistrationRequestStorePort} using {@link RegistrationRequestJpaRepository}.
 *
 * <p>Maps between the saved row and the {@link RegistrationContext} the application works with.
 */
@Component
public class RegistrationRequestStoreAdapter implements RegistrationRequestStorePort {

    private final RegistrationRequestJpaRepository repository;

    public RegistrationRequestStoreAdapter(RegistrationRequestJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<RegistrationContext> findByRequestId(String requestId) {
        throw new UnsupportedOperationException("TODO: implement RegistrationRequestStoreAdapter.findByRequestId");
    }

    @Override
    public void save(RegistrationContext context) {
        throw new UnsupportedOperationException("TODO: implement RegistrationRequestStoreAdapter.save");
    }
}
