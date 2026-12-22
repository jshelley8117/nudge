package com.nudge.core_java.registration.config;

import java.util.List;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nudge.core_java.registration.adapter.out.plaid.PlaidProperties;
import com.nudge.core_java.registration.application.port.out.PlaidPort;
import com.nudge.core_java.registration.application.port.out.RegistrationRequestStorePort;
import com.nudge.core_java.registration.application.port.out.UserRepositoryPort;
import com.nudge.core_java.registration.application.service.LinkBankAccountService;
import com.nudge.core_java.registration.application.service.RegistrationService;
import com.nudge.core_java.registration.application.statemachine.CreateLinkTokenStep;
import com.nudge.core_java.registration.application.statemachine.PersistUserStep;
import com.nudge.core_java.registration.application.statemachine.RegistrationStateMachine;
import com.nudge.core_java.registration.application.statemachine.RegistrationStep;

/**
 * Spring configuration that builds the registration use case from its parts.
 *
 * <p>The application classes have no Spring annotations, so they are created here with {@code @Bean}
 * methods. Spring then supplies the adapter beans (such as {@code PlaidAdapter}) to these methods
 * by matching the port interface types.
 */
@Configuration
@EnableConfigurationProperties(PlaidProperties.class)
public class RegistrationConfig {

    @Bean
    CreateLinkTokenStep createLinkTokenStep(PlaidPort plaidPort) {
        return new CreateLinkTokenStep(plaidPort);
    }

    @Bean
    PersistUserStep persistUserStep(UserRepositoryPort userRepository) {
        return new PersistUserStep(userRepository);
    }

    @Bean
    RegistrationStateMachine registrationStateMachine(List<RegistrationStep> steps) {
        return new RegistrationStateMachine(steps);
    }

    @Bean
    RegistrationService registrationService(
            RegistrationStateMachine stateMachine,
            RegistrationRequestStorePort requestStore,
            UserRepositoryPort userRepository) {
        return new RegistrationService(stateMachine, requestStore, userRepository);
    }

    @Bean
    LinkBankAccountService linkBankAccountService(UserRepositoryPort userRepository, PlaidPort plaidPort) {
        return new LinkBankAccountService(userRepository, plaidPort);
    }
}
