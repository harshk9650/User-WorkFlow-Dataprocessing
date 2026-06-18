package com.workflowmanager.model;

/**
 * Defines the access levels available to a {@link User}.
 * Used by service-layer logic to make authorization decisions.
 */
public enum UserRole {
    ADMIN,
    MANAGER,
    STANDARD_USER,
    GUEST
}
