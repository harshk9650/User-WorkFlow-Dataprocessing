package com.workflowmanager.workflow;

import java.util.HashMap;
import java.util.Map;

/**
 * A simple shared data bag passed between workflow steps.
 * Encapsulates internal storage behind a controlled get/put API.
 */
public class WorkflowContext {

    private final Map<String, Object> attributes = new HashMap<>();

    public void put(String key, Object value) {
        attributes.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) attributes.get(key);
    }

    public boolean has(String key) {
        return attributes.containsKey(key);
    }

    @Override
    public String toString() {
        return "WorkflowContext" + attributes;
    }
}
