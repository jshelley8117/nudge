package com.nudge.core_java.registration.adapter.out.persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.nudge.core_java.registration.application.port.out.UserRepositoryPort;
import com.nudge.core_java.registration.domain.Email;
import com.nudge.core_java.registration.domain.PlaidVerificationResult;
import com.nudge.core_java.registration.domain.User;

/**
 * Adapter that implements {@link UserRepositoryPort} on top of Cloud SQL via Spring Data JPA.
 *
 * <p>It translates between domain objects and entities using {@link UserMapper}, so callers only
 * ever see {@link User}.
 */
@Component
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;
    private final AccessTokenCipher accessTokenCipher;

    public UserPersistenceAdapter(
            UserJpaRepository userJpaRepository, UserMapper userMapper, AccessTokenCipher accessTokenCipher) {
        this.userJpaRepository = userJpaRepository;
        this.userMapper = userMapper;
        this.accessTokenCipher = accessTokenCipher;
    }

    @Override
    public boolean existsByEmail(Email email) {
        return userJpaRepository.existsByEmail(email.value());
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userJpaRepository.findById(id).map(userMapper::toDomain);
    }

    @Override
    public User save(User user) {
        return userMapper.toDomain(userJpaRepository.save(userMapper.toEntity(user)));
    }

    /** TODO: find the user, then call activate(...) with the item ID and the encrypted access token, in one transaction. */
    @Override
    @Transactional
    public void activate(UUID userId, PlaidVerificationResult result) {
        throw new UnsupportedOperationException("TODO: implement UserPersistenceAdapter.activate");
    }
}
