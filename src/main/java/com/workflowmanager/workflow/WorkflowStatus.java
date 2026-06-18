package com.workflowmanager.workflow;

/**
 * Represents the lifecycle states a {@link Workflow} can be in.
 */
public enum WorkflowStatus {
    CREATED,
    IN_PROGRESS,
    COMPLETED,
    FAILED,
    CANCELLED
}
