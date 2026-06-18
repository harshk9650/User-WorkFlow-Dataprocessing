package com.workflowmanager.service;

import com.workflowmanager.exception.WorkflowExecutionException;
import com.workflowmanager.model.User;
import com.workflowmanager.util.DataProcessor;
import com.workflowmanager.workflow.Workflow;
import com.workflowmanager.workflow.WorkflowContext;
import com.workflowmanager.workflow.WorkflowStatus;
import com.workflowmanager.workflow.steps.DataProcessingStep;
import com.workflowmanager.workflow.steps.NotificationStep;
import com.workflowmanager.workflow.steps.ValidationStep;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/**
 * Builds reusable {@link Workflow} instances and runs them against a
 * given user and dataset. Centralizes application logic for "how a
 * standard onboarding/data workflow is assembled" so calling code
 * doesn't need to know about individual step classes.
 */
public class WorkflowService {

    private final Map<String, Workflow> workflowHistory = new ConcurrentHashMap<>();

    /**
     * Builds the standard processing workflow: validate user -> process
     * data -> notify user. Each step is independently reusable and
     * could be reordered or swapped out without touching this method's
     * callers.
     */
    public Workflow buildStandardWorkflow(DataProcessor<String, String> processor) {
        Workflow workflow = new Workflow("Standard User Data Workflow");
        workflow.addStep(new ValidationStep())
                .addStep(new DataProcessingStep(processor))
                .addStep(new NotificationStep());
        return workflow;
    }

    public WorkflowStatus execute(Workflow workflow, User user, List<String> rawRecords) {
        if (workflow.getSteps().isEmpty()) {
            throw new WorkflowExecutionException(
                    "Cannot execute workflow '" + workflow.getName() + "' with no steps defined");
        }

        WorkflowContext context = new WorkflowContext();
        context.put("user", user);
        context.put("rawRecords", rawRecords);

        WorkflowStatus result = workflow.run(context);
        workflowHistory.put(workflow.getId(), workflow);
        return result;
    }

    public Map<String, Workflow> getWorkflowHistory() {
        return workflowHistory;
    }
}
