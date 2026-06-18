package com.workflowmanager.service;

import com.workflowmanager.exception.UserNotFoundException;
import com.workflowmanager.model.User;
import com.workflowmanager.model.UserRole;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Encapsulates all user-related application logic: registration,
 * lookup, role management, and deactivation.
 * <p>
 * In a full-stack version of this project this would delegate to a
 * database repository; here an in-memory store keeps the module
 * self-contained while preserving the same public API shape.
 */
public class UserService {

    private final Map<String, User> usersById = new ConcurrentHashMap<>();

    public User registerUser(String username, String email, UserRole role) {
        User user = new User(username, email, role);
        usersById.put(user.getId(), user);
        return user;
    }

    public User getUserById(String id) {
        return Optional.ofNullable(usersById.get(id))
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public Map<String, User> getAllUsers() {
        return new LinkedHashMap<>(usersById);
    }

    public User promote(String userId, UserRole newRole) {
        User user = getUserById(userId);
        user.setRole(newRole);
        return user;
    }

    public void deactivateUser(String userId) {
        User user = getUserById(userId);
        user.deactivate();
    }

    public long countActiveUsers() {
        return usersById.values().stream()
                .filter(User::isActive)
                .count();
    }
}
