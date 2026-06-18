package com.workflowmanager.workflow;

import com.workflowmanager.model.BaseEntity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A configurable, reusable workflow made up of an ordered list of
 * {@link WorkflowStep} instances.
 * <p>
 * Extends {@link BaseEntity} (INHERITANCE) and relies on POLYMORPHISM:
 * the engine has no knowledge of concrete step types — it only calls
 * {@code step.run(context)} and reacts to the boolean result.
 */
public class Workflow extends BaseEntity {

    private final String name;
    private final List<WorkflowStep> steps = new ArrayList<>();
    private WorkflowStatus status;

    public Workflow(String name) {
        super();
        this.name = name;
        this.status = WorkflowStatus.CREATED;
    }

    public Workflow addStep(WorkflowStep step) {
        steps.add(step);
        touch();
        return this; // fluent builder-style API
    }

    public List<WorkflowStep> getSteps() {
        return Collections.unmodifiableList(steps);
    }

    public WorkflowStatus getStatus() {
        return status;
    }

    public String getName() {
        return name;
    }

    /**
     * Executes every step in order. Stops early if a step reports failure.
     *
     * @param context shared data available to all steps
     * @return final status of the workflow run
     */
    public WorkflowStatus run(WorkflowContext context) {
        status = WorkflowStatus.IN_PROGRESS;
        touch();

        for (WorkflowStep step : steps) {
            boolean success = step.run(context);
            if (!success) {
                status = WorkflowStatus.FAILED;
                touch();
                return status;
            }
        }

        status = WorkflowStatus.COMPLETED;
        touch();
        return status;
    }

    public void cancel() {
        if (status == WorkflowStatus.IN_PROGRESS || status == WorkflowStatus.CREATED) {
            status = WorkflowStatus.CANCELLED;
            touch();
        }
    }

    @Override
    public String describe() {
        return String.format("Workflow[id=%s, name=%s, status=%s, steps=%d]",
                getId(), name, status, steps.size());
    }
}
