package com.workflowmanager;

import com.workflowmanager.model.User;
import com.workflowmanager.model.UserRole;
import com.workflowmanager.service.UserService;
import com.workflowmanager.service.WorkflowService;
import com.workflowmanager.util.TextNormalizationProcessor;
import com.workflowmanager.workflow.Workflow;
import com.workflowmanager.workflow.WorkflowStatus;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WorkflowServiceTest {

    @Test
    void standardWorkflowCompletesForActiveUser() {
        UserService userService = new UserService();
        WorkflowService workflowService = new WorkflowService();

        User user = userService.registerUser("test_user", "test@example.com", UserRole.STANDARD_USER);
        Workflow workflow = workflowService.buildStandardWorkflow(new TextNormalizationProcessor());

        WorkflowStatus status = workflowService.execute(workflow, user, List.of("  Raw Data  "));

        assertEquals(WorkflowStatus.COMPLETED, status);
        assertEquals(3, workflow.getSteps().size());
    }

    @Test
    void workflowFailsForInactiveUser() {
        UserService userService = new UserService();
        WorkflowService workflowService = new WorkflowService();

        User user = userService.registerUser("inactive_user", "inactive@example.com", UserRole.GUEST);
        userService.deactivateUser(user.getId());

        Workflow workflow = workflowService.buildStandardWorkflow(new TextNormalizationProcessor());
        WorkflowStatus status = workflowService.execute(workflow, user, List.of("data"));

        assertEquals(WorkflowStatus.FAILED, status);
    }

    @Test
    void workflowFailsWhenNoRecordsProvided() {
        UserService userService = new UserService();
        WorkflowService workflowService = new WorkflowService();

        User user = userService.registerUser("active_user", "active@example.com", UserRole.MANAGER);
        Workflow workflow = workflowService.buildStandardWorkflow(new TextNormalizationProcessor());

        WorkflowStatus status = workflowService.execute(workflow, user, List.of());

        assertEquals(WorkflowStatus.FAILED, status);
    }
}
