package com.nudge.core_java.registration.adapter.out.persistence;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for {@link UserEntity}.
 *
 * <p>This is an interface, not a class: Spring Data generates the implementation at startup. Methods
 * named like {@code existsByEmail} are turned into queries from their names, so no SQL is needed.
 */
public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

    boolean existsByEmail(String email);
}
