package com.nudge.core_java.registration.adapter.out.persistence;

import org.springframework.stereotype.Component;

import com.nudge.core_java.registration.domain.User;

/**
 * Converts between the domain {@link User} and the database {@link UserEntity}.
 *
 * <p>Keeping this translation in one place means the domain never needs to know about JPA, and the
 * entity never needs to know about the domain's rules.
 */
@Component
public class UserMapper {

    /** TODO: build a UserEntity from the domain User. */
    public UserEntity toEntity(User user) {
        throw new UnsupportedOperationException("TODO: implement UserMapper.toEntity");
    }

    /** TODO: build a domain User from the entity. Wrap the email in an Email value object. */
    public User toDomain(UserEntity entity) {
        throw new UnsupportedOperationException("TODO: implement UserMapper.toDomain");
    }
}
