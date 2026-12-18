package com.nudge.core_java.registration.application.statemachine;

/**
 * One unit of work in the registration flow, moving the run from one state to the next.
 *
 * <p>Each step declares the state it starts from ({@link #from()}) and the state it leaves the run
 * in ({@link #to()}). {@link RegistrationStateMachine} uses {@code from()} to pick the step to run
 * next, which is how a run resumes from wherever it stopped.
 */
public interface RegistrationStep {

    RegistrationState from();

    RegistrationState to();

    RegistrationContext execute(RegistrationContext context);
}
