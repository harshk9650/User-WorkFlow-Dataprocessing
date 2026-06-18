package com.workflowmanager.workflow.steps;

import com.workflowmanager.model.User;
import com.workflowmanager.workflow.WorkflowContext;
import com.workflowmanager.workflow.WorkflowStep;

/**
 * Final step in most workflows: simulates notifying the user that
 * processing has completed. In a production system this might call
 * an email/SMS service; here it demonstrates the pattern of swapping
 * in different concrete steps without changing the engine itself.
 */
public class NotificationStep extends WorkflowStep {

    public NotificationStep() {
        super("User Notification");
    }

    @Override
    public boolean execute(WorkflowContext context) {
        User user = context.get("user");
        Object processedRecords = context.get("processedRecords");

        String recordInfo = (processedRecords instanceof java.util.List)
                ? ((java.util.List<?>) processedRecords).size() + " record(s)"
                : "no records";

        System.out.println("Notifying " + (user != null ? user.getEmail() : "unknown user")
                + " that processing completed for " + recordInfo);
        return true;
    }
}
