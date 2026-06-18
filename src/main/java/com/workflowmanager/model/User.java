package com.workflowmanager.model;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Represents an application user.
 * <p>
 * Demonstrates INHERITANCE (extends {@link BaseEntity} to reuse common
 * entity behavior) and ENCAPSULATION (fields are private; mutation only
 * happens through validated setters).
 */
public class User extends BaseEntity {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    private String username;
    private String email;
    private UserRole role;
    private boolean active;

    public User(String username, String email, UserRole role) {
        super();
        setUsername(username);
        setEmail(email);
        this.role = Objects.requireNonNull(role, "role cannot be null");
        this.active = true;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be blank");
        }
        this.username = username.trim();
        touch();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email address: " + email);
        }
        this.email = email.toLowerCase();
        touch();
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = Objects.requireNonNull(role, "role cannot be null");
        touch();
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
        touch();
    }

    public void activate() {
        this.active = true;
        touch();
    }

    /**
     * Implementation of the abstract contract from {@link BaseEntity}.
     * Demonstrates POLYMORPHISM: callers holding a BaseEntity reference
     * will invoke this specialized version at runtime.
     */
    @Override
    public String describe() {
        return String.format("User[id=%s, username=%s, role=%s, active=%s]",
                getId(), username, role, active);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return getId().equals(user.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
