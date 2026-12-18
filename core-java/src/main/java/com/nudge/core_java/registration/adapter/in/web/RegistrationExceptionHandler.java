package com.nudge.core_java.registration.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nudge.core_java.registration.domain.DuplicateRegistrationRequestException;
import com.nudge.core_java.registration.domain.UserAlreadyActiveException;
import com.nudge.core_java.registration.domain.UserAlreadyExistsException;
import com.nudge.core_java.registration.domain.UserNotFoundException;

/**
 * Turns registration errors into HTTP responses, using the standard RFC 9457 {@link ProblemDetail} format.
 *
 * <p>{@code @RestControllerAdvice} applies these handlers to the registration controller only, so
 * other modules keep their own error handling.
 */
@RestControllerAdvice(assignableTypes = RegistrationController.class)
public class RegistrationExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ProblemDetail handleAlreadyExists(UserAlreadyExistsException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(DuplicateRegistrationRequestException.class)
    public ProblemDetail handleDuplicateRequest(DuplicateRegistrationRequestException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(UserAlreadyActiveException.class)
    public ProblemDetail handleAlreadyActive(UserAlreadyActiveException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    /** Unknown user and wrong secret share one response, so callers cannot probe for user IDs. */
    @ExceptionHandler(UserNotFoundException.class)
    public ProblemDetail handleNotFound(UserNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleInvalidInput(IllegalArgumentException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
}
