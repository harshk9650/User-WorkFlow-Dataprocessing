package com.workflowmanager.workflow.steps;

import com.workflowmanager.model.User;
import com.workflowmanager.workflow.WorkflowContext;
import com.workflowmanager.workflow.WorkflowStep;

/**
 * Validates that a user attached to the workflow context is active
 * before any further processing happens.
 */
public class ValidationStep extends WorkflowStep {

    public ValidationStep() {
        super("User Validation");
    }

    @Override
    public boolean execute(WorkflowContext context) {
        User user = context.get("user");
        if (user == null) {
            System.out.println("Validation failed: no user present in context");
            return false;
        }
        if (!user.isActive()) {
            System.out.println("Validation failed: user " + user.getUsername() + " is inactive");
            return false;
        }
        context.put("validated", true);
        return true;
    }
}
