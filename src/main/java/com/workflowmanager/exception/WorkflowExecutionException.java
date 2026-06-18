package com.workflowmanager.exception;

/**
 * Thrown when a workflow cannot be executed due to invalid
 * configuration (e.g. no steps defined).
 */
public class WorkflowExecutionException extends RuntimeException {

    public WorkflowExecutionException(String message) {
        super(message);
    }
}
