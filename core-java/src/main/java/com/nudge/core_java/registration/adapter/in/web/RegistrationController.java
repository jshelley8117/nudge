package com.nudge.core_java.registration.adapter.in.web;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nudge.core_java.registration.api.LinkBankAccountCommand;
import com.nudge.core_java.registration.api.LinkBankAccountUseCase;
import com.nudge.core_java.registration.api.RegisterUserUseCase;

/**
 * Inbound HTTP adapter: exposes registration as {@code POST /api/registrations}, plus the bank-link
 * step at {@code POST /api/registrations/{userId}/bank-link}.
 *
 * <p>It only translates HTTP to a use case call and back. It holds no business logic, and it depends
 * on the use case interfaces rather than on the service classes.
 */
@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    static final String REGISTRATION_SECRET_HEADER = "X-Registration-Secret";

    private final RegisterUserUseCase registerUser;
    private final LinkBankAccountUseCase linkBankAccount;

    public RegistrationController(RegisterUserUseCase registerUser, LinkBankAccountUseCase linkBankAccount) {
        this.registerUser = registerUser;
        this.linkBankAccount = linkBankAccount;
    }

    @PostMapping
    public ResponseEntity<RegisterUserResponse> register(@RequestBody RegisterUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RegisterUserResponse.from(registerUser.register(request.toCommand())));
    }

    @PostMapping("/{userId}/bank-link")
    public ResponseEntity<Void> linkBankAccount(
            @PathVariable UUID userId,
            @RequestHeader(REGISTRATION_SECRET_HEADER) String registrationSecret,
            @RequestBody LinkBankAccountRequest request) {
        linkBankAccount.linkBankAccount(
                new LinkBankAccountCommand(userId, registrationSecret, request.publicToken()));
        return ResponseEntity.noContent().build();
    }
}
