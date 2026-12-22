package com.nudge.core_java.registration.application.service;

import com.nudge.core_java.registration.api.LinkBankAccountCommand;
import com.nudge.core_java.registration.api.LinkBankAccountUseCase;
import com.nudge.core_java.registration.application.port.out.PlaidPort;
import com.nudge.core_java.registration.application.port.out.UserRepositoryPort;

/**
 * Implements step 2 of registration: exchanges the Plaid public token and activates the user.
 *
 * <p>This is a plain request with no state machine. If it fails, the client can retry it, because
 * the user stays {@code PENDING_BANK_LINK} until the exchange and the save both succeed.
 */
public class LinkBankAccountService implements LinkBankAccountUseCase {

    private final UserRepositoryPort userRepository;
    private final PlaidPort plaidPort;

    public LinkBankAccountService(UserRepositoryPort userRepository, PlaidPort plaidPort) {
        this.userRepository = userRepository;
        this.plaidPort = plaidPort;
    }

    @Override
    public void linkBankAccount(LinkBankAccountCommand command) {
        // TODO: step 2 of registration. Suggested order:
        //   1. Load the user by id. A missing user or a wrong secret must both throw UserNotFoundException.
        //   2. If the user is not PENDING_BANK_LINK, throw UserAlreadyActiveException.
        //   3. Exchange the public token with plaidPort, then activate the user with userRepository.
        throw new UnsupportedOperationException("TODO: implement LinkBankAccountService.linkBankAccount");
    }
}
