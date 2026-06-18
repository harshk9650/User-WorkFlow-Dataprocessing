package com.workflowmanager.model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Abstract base class for all persistable entities in the system.
 * <p>
 * Demonstrates ABSTRACTION (common entity behavior is defined here and
 * specialized by subclasses) and ENCAPSULATION (internal state is private
 * and only exposed through controlled getters).
 */
public abstract class BaseEntity {

    private final String id;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    protected BaseEntity() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Marks the entity as updated. Subclasses call this whenever
     * mutable state changes, keeping audit metadata consistent.
     */
    protected void touch() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Each entity must describe itself for logging/auditing purposes.
     * Forces subclasses to provide meaningful, type-specific detail (ABSTRACTION).
     */
    public abstract String describe();
}
