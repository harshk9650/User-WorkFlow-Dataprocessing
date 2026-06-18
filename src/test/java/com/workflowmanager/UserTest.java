package com.workflowmanager;

import com.workflowmanager.model.User;
import com.workflowmanager.model.UserRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void createsUserWithValidData() {
        User user = new User("john_doe", "john@example.com", UserRole.STANDARD_USER);

        assertEquals("john_doe", user.getUsername());
        assertEquals("john@example.com", user.getEmail());
        assertEquals(UserRole.STANDARD_USER, user.getRole());
        assertTrue(user.isActive());
        assertNotNull(user.getId());
    }

    @Test
    void rejectsInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new User("john_doe", "not-an-email", UserRole.STANDARD_USER));
    }

    @Test
    void rejectsBlankUsername() {
        assertThrows(IllegalArgumentException.class,
                () -> new User("   ", "john@example.com", UserRole.STANDARD_USER));
    }

    @Test
    void deactivateAndActivateTogglesState() {
        User user = new User("jane_doe", "jane@example.com", UserRole.ADMIN);

        user.deactivate();
        assertFalse(user.isActive());

        user.activate();
        assertTrue(user.isActive());
    }

    @Test
    void describeReturnsMeaningfulSummary() {
        User user = new User("jane_doe", "jane@example.com", UserRole.ADMIN);
        String description = user.describe();

        assertTrue(description.contains("jane_doe"));
        assertTrue(description.contains("ADMIN"));
    }
}
