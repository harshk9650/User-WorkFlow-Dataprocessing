package com.workflowmanager.exception;

/**
 * Thrown when an operation references a user that cannot be found
 * in the {@code UserService} registry.
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String userId) {
        super("No user found with id: " + userId);
    }
}
