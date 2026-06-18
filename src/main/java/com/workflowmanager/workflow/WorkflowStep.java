package com.workflowmanager.workflow;

/**
 * Abstract representation of a single unit of work inside a {@link Workflow}.
 * <p>
 * This is the central ABSTRACTION of the workflow engine: each concrete step
 * (validation, transformation, notification, etc.) implements {@link #execute}
 * differently, while sharing the same reusable lifecycle (logging, naming).
 * Concrete subclasses are interchangeable wherever a WorkflowStep is expected,
 * which is what enables POLYMORPHISM when a {@link Workflow} runs its steps.
 */
public abstract class WorkflowStep {

    private final String stepName;

    protected WorkflowStep(String stepName) {
        this.stepName = stepName;
    }

    public String getStepName() {
        return stepName;
    }

    /**
     * Executes this step's logic against the shared context.
     *
     * @param context shared data passed between steps in the same workflow
     * @return true if the step succeeded and the workflow should continue,
     *         false if execution should halt
     */
    public abstract boolean execute(WorkflowContext context);

    /**
     * Template method that wraps execute() with consistent logging.
     * Demonstrates reuse of common behavior across all step types.
     */
    public final boolean run(WorkflowContext context) {
        System.out.println("[STEP START] " + stepName);
        boolean result;
        try {
            result = execute(context);
        } catch (Exception e) {
            System.out.println("[STEP ERROR] " + stepName + " -> " + e.getMessage());
            return false;
        }
        System.out.println("[STEP END]   " + stepName + " -> success=" + result);
        return result;
    }
}
