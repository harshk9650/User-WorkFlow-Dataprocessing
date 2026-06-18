package com.workflowmanager;

import com.workflowmanager.model.User;
import com.workflowmanager.model.UserRole;
import com.workflowmanager.service.UserService;
import com.workflowmanager.service.WorkflowService;
import com.workflowmanager.util.KeywordMaskingProcessor;
import com.workflowmanager.util.TextNormalizationProcessor;
import com.workflowmanager.workflow.Workflow;
import com.workflowmanager.workflow.WorkflowStatus;

import java.util.List;

/**
 * Entry point that demonstrates the User Workflow & Data Processing
 * Manager end to end: registering users, building a reusable workflow,
 * and running it against sample data using two different pluggable
 * data processors.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== User Workflow & Data Processing Manager ===\n");

        UserService userService = new UserService();
        WorkflowService workflowService = new WorkflowService();

        // 1. Register users (application logic / OOP encapsulation)
        User alice = userService.registerUser("alice", "alice@example.com", UserRole.MANAGER);
        User bob = userService.registerUser("bob", "bob@example.com", UserRole.STANDARD_USER);
        userService.deactivateUser(bob.getId());

        System.out.println(alice.describe());
        System.out.println(bob.describe());
        System.out.println("Active users: " + userService.countActiveUsers() + "\n");

        // 2. Sample raw data to process
        List<String> rawRecords = List.of(
                "   Customer Email: ALICE@example.com   ",
                "Note: contact phone is sensitive",
                "  Order status: PENDING  "
        );

        // 3. Run the workflow with a text-normalization processor (polymorphism)
        System.out.println("--- Running workflow with TextNormalizationProcessor ---");
        Workflow normalizeWorkflow = workflowService.buildStandardWorkflow(new TextNormalizationProcessor());
        WorkflowStatus status1 = workflowService.execute(normalizeWorkflow, alice, rawRecords);
        System.out.println("Final status: " + status1 + "\n");

        // 4. Run a second workflow using a different processor implementation
        System.out.println("--- Running workflow with KeywordMaskingProcessor ---");
        Workflow maskingWorkflow = workflowService.buildStandardWorkflow(
                new KeywordMaskingProcessor("phone", "email"));
        WorkflowStatus status2 = workflowService.execute(maskingWorkflow, alice, rawRecords);
        System.out.println("Final status: " + status2 + "\n");

        // 5. Demonstrate workflow failure path (inactive user)
        System.out.println("--- Running workflow for inactive user (expected to fail) ---");
        Workflow failingWorkflow = workflowService.buildStandardWorkflow(new TextNormalizationProcessor());
        WorkflowStatus status3 = workflowService.execute(failingWorkflow, bob, rawRecords);
        System.out.println("Final status: " + status3 + "\n");

        System.out.println("Total workflows executed: " + workflowService.getWorkflowHistory().size());
    }
}
