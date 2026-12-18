package com.nudge.core_java.registration.application.statemachine;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Runs registration steps in order, from the state a run is currently in until it completes.
 *
 * <p>The steps are indexed by the state they start from, so a run that was saved mid-way (for
 * example after Plaid verification) can resume at the right step instead of starting over.
 */
public class RegistrationStateMachine {

    private final Map<RegistrationState, RegistrationStep> stepsByFrom;

    public RegistrationStateMachine(List<RegistrationStep> steps) {
        this.stepsByFrom = steps.stream()
                .collect(Collectors.toMap(RegistrationStep::from, Function.identity()));
    }

    /** TODO: loop from the context's state, looking up each step in stepsByFrom, until COMPLETED. */
    public RegistrationContext run(RegistrationContext context) {
        throw new UnsupportedOperationException("TODO: implement RegistrationStateMachine.run");
    }
}
