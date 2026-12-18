package com.nudge.core_java.registration.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for {@link RegistrationRequestEntity}, keyed by request ID.
 *
 * <p>An interface, like {@link UserJpaRepository}: Spring Data provides the implementation.
 */
public interface RegistrationRequestJpaRepository extends JpaRepository<RegistrationRequestEntity, String> {
}
