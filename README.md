# User Workflow & Data Processing Manager

A Java-based application that models reusable **user workflow** handling and
**data processing** pipelines using solid object-oriented design. Built with
**Java**, **Maven**, and **Git**.

## Overview

This project simulates a common backend pattern: a user performs some action,
the system validates and processes related data through a configurable
pipeline, and the user is notified of the outcome. The emphasis is on clean
OOP architecture and reusable, modular components rather than any specific
framework.

## Tech Stack

- **Java 17**
- **Maven** (dependency management & build lifecycle)
- **Git** (version control)
- **JUnit 5** (unit testing)

## Object-Oriented Design

| Concept | Where it's used |
|---|---|
| **Abstraction** | `BaseEntity` and `WorkflowStep` define abstract contracts (`describe()`, `execute()`) that subclasses must implement. `DataProcessor<T, R>` abstracts "transform an item" without specifying how. |
| **Encapsulation** | `User` and `Workflow` keep their fields `private`, exposing controlled getters/setters with validation (e.g. email format checking, null checks). |
| **Inheritance** | `User` and `Workflow` extend `BaseEntity`, reusing id/timestamp/audit logic. Concrete workflow steps extend `WorkflowStep`. |
| **Polymorphism** | `Workflow.run()` calls `step.run(context)` on a list of `WorkflowStep` references without knowing which concrete step is executing. `WorkflowService` can plug in any `DataProcessor` implementation (`TextNormalizationProcessor`, `KeywordMaskingProcessor`) interchangeably. |

## Project Structure

```
src/main/java/com/workflowmanager/
├── Main.java                     # Application entry point / demo
├── model/
│   ├── BaseEntity.java           # Abstract base for all entities
│   ├── User.java                 # User entity (extends BaseEntity)
│   └── UserRole.java              # Role enum
├── workflow/
│   ├── Workflow.java              # Orchestrates steps, tracks status
│   ├── WorkflowStep.java          # Abstract step contract + template method
│   ├── WorkflowContext.java       # Shared data passed between steps
│   ├── WorkflowStatus.java        # Lifecycle states
│   └── steps/
│       ├── ValidationStep.java
│       ├── DataProcessingStep.java
│       └── NotificationStep.java
├── util/
│   ├── DataProcessor.java         # Generic processing contract
│   ├── TextNormalizationProcessor.java
│   └── KeywordMaskingProcessor.java
├── service/
│   ├── UserService.java           # User application logic
│   └── WorkflowService.java       # Builds & executes workflows
└── exception/
    ├── UserNotFoundException.java
    └── WorkflowExecutionException.java
```

## Building & Running

```bash
# Compile, run tests, and package into a jar
mvn clean package

# Run the application
java -jar target/workflow-manager.jar
```

## Sample Output

```
=== User Workflow & Data Processing Manager ===

User[id=..., username=alice, role=MANAGER, active=true]
User[id=..., username=bob, role=STANDARD_USER, active=false]
Active users: 1

--- Running workflow with TextNormalizationProcessor ---
[STEP START] User Validation
[STEP END]   User Validation -> success=true
[STEP START] Data Processing
Processed 3 record(s)
[STEP END]   Data Processing -> success=true
[STEP START] User Notification
Notifying alice@example.com that processing completed for 3 record(s)
[STEP END]   User Notification -> success=true
Final status: COMPLETED
```

## Running Tests

```bash
mvn test
```

Unit tests cover user validation, data processors, and workflow execution
(including the failure path for inactive users and empty datasets).

## Possible Extensions

- Persist users/workflows to a real database (JDBC + a repository layer)
- Add a REST API layer (Spring Boot / Jakarta EE) on top of the existing
  service classes without changing core OOP design
- Add more `DataProcessor` implementations (e.g. JSON parsing, CSV ingestion)
