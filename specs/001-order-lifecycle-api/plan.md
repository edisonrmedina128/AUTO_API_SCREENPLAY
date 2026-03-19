# Implementation Plan: Baseline Order Lifecycle Validation

**Branch**: `001-order-lifecycle-api` | **Date**: 2026-03-19 | **Spec**: `/home/edison-reinoso/Escritorio/sofka/semana6/AUTO_API_SCREENPLAY/specs/001-order-lifecycle-api/spec.md`
**Input**: Feature specification from `/specs/001-order-lifecycle-api/spec.md`

## Summary

Build a Java 17 and Gradle API automation suite that uses Serenity BDD,
Cucumber, and Screenplay REST to validate one coherent order lifecycle scenario
against `../FoodTech-Kitchen-Services2`. The scenario will sign in with the
seeded operator account, create a mixed-item order, discover the generated
`orderId` through station task queries, start one task through the public API,
and verify the order status changes from `PENDING` to `IN_PREPARATION` using
only the supported `POST`, `GET`, and `PATCH` operations.

## Technical Context

**Language/Version**: Java 17
**Primary Dependencies**: Gradle, Serenity BDD, Cucumber JVM, Serenity Screenplay REST, Rest Assured, Jackson, JUnit 5, AssertJ
**Storage**: External API responses plus versioned fixture files in `src/test/resources/testdata/`; scenario state kept in actor memory only
**Testing**: Gradle test execution with Serenity reporting and Cucumber feature coverage
**Target Platform**: Local JVM and CI runner targeting the backend at `../FoodTech-Kitchen-Services2`
**Project Type**: API automation suite
**Performance Goals**: The baseline scenario completes in under 2 minutes
locally and produces a readable Serenity report in the same test run
**Constraints**: Only one coherent end-to-end scenario; only supported public
HTTP operations may be used (`POST`, `GET`, `PATCH`); authentication is required
for order and task endpoints; repeated `GET` calls are allowed when needed to
discover `orderId` or confirm state transitions; no database manipulation or
hidden internal hooks
**Scale/Scope**: One P1 scenario, one actor, one seeded operator account, one
stable mixed order fixture, and the five public endpoints required for sign-in,
order creation, task lookup, task start, and order-status validation

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- [x] Gherkin scenarios are written in business language and validate observable outcomes.
- [x] Scenarios are independently executable and deterministic, with isolated data and no order dependency.
- [x] Responsibilities are assigned cleanly across Screenplay abilities, tasks, interactions, questions, and step definitions.
- [x] Assertions target public behavior and business outcomes, not brittle implementation details.
- [x] Test data, environment configuration, and Serenity reporting impacts are explicitly planned.

**Gate Result (pre-design)**: PASS. The approved specification already fixes the
scenario to one seeded account, one stable order flow, and observable
status-based assertions.

**Gate Result (post-design)**: PASS. The design keeps step definitions thin,
routes HTTP calls through Screenplay interactions and tasks, externalizes
configuration, and uses only public state transitions from the target service.

## Project Structure

### Documentation (this feature)

```text
specs/001-order-lifecycle-api/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── order-lifecycle-api.yaml
└── tasks.md
```

### Source Code (repository root)

```text
build.gradle
settings.gradle
gradle.properties
serenity.conf
src/
└── test/
    ├── java/
    │   └── com/foodtech/automation/
    │       ├── abilities/
    │       │   ├── CallAnApi.java
    │       │   └── UseAuthenticationToken.java
    │       ├── hooks/
    │       │   └── ScenarioHooks.java
    │       ├── interactions/
    │       │   ├── Login.java
    │       │   ├── CreateOrder.java
    │       │   ├── GetTasksByStation.java
    │       │   ├── StartTaskPreparation.java
    │       │   └── GetOrderStatus.java
    │       ├── models/
    │       │   ├── requests/
    │       │   ├── responses/
    │       │   └── fixtures/
    │       ├── questions/
    │       │   ├── TheAuthenticationResult.java
    │       │   ├── TheCreatedOrderAcknowledgement.java
    │       │   ├── TheStationTasksForOrder.java
    │       │   ├── TheStartedTaskState.java
    │       │   └── TheOrderStatus.java
    │       ├── runners/
    │       │   └── OrderLifecycleRunner.java
    │       ├── stepdefinitions/
    │       │   └── OrderLifecycleStepDefinitions.java
    │       ├── tasks/
    │       │   ├── SignInAsSeededOperator.java
    │       │   ├── SubmitMixedOrder.java
    │       │   ├── DiscoverOrderTasks.java
    │       │   ├── BeginPreparationForFirstTask.java
    │       │   └── CheckOrderLifecycle.java
    │       └── utils/
    │           ├── EnvironmentConfig.java
    │           ├── TestDataFactory.java
    │           └── ScenarioMemoryKeys.java
    └── resources/
        ├── features/
        │   └── orders/
        │       └── order-lifecycle.feature
        ├── testdata/
        │   ├── auth/
        │   │   └── seeded-operator.json
        │   └── orders/
        │       └── mixed-order.json
        └── config/
            ├── application-local.properties
            └── application-ci.properties
```

**Structure Decision**: Use a single `com.foodtech.automation` test package with
thin step definitions that delegate to Screenplay tasks. Keep request/response
shapes in `models`, pure extraction logic in `questions`, and environment/state
helpers in `utils`. Store business-facing Gherkin under
`src/test/resources/features/orders` and fixed fixtures under
`src/test/resources/testdata` so data changes remain visible and versioned.

## Phase 0: Research Summary

Research decisions are documented in `research.md`. The main outcomes are:

1. The workshop flow will use the public login, create-order, task-query,
   start-task, and order-status endpoints only.
2. The scenario will derive `orderId` from `GET /api/tasks/station/{station}`
   because `POST /api/orders` returns only table number, task count, and a
   message.
3. The seeded operator account from the backend test profile will be reused for
   deterministic execution.
4. Environment-specific values will be loaded through properties and Serenity
   system properties, not hard-coded into tasks or steps.
5. Scenario state will be stored in actor memory keys so one end-to-end flow can
   share token, table number, discovered `orderId`, and task identifiers safely.

## Phase 1: Design & Contracts

### Data Model

The logical automation data model is captured in `data-model.md`. It includes:

- Seeded operator credentials and authentication token
- Stable order fixture with table number and mixed products
- Station task snapshots returned by the target service
- Order-status snapshots derived from the service
- Scenario memory used to bridge API calls without global state

### Interface Contracts

The consumed API contract for the baseline scenario is documented in
`contracts/order-lifecycle-api.yaml`. It captures the request and response
shapes for:

- `POST /api/auth/login`
- `POST /api/orders`
- `GET /api/tasks/station/{station}`
- `PATCH /api/tasks/{id}/start`
- `GET /api/orders/{orderId}/status`

### Quickstart

`quickstart.md` describes how to:

1. Start the target backend in the `test` profile
2. Reuse the seeded operator account
3. Point the automation suite at the backend with environment-based config
4. Run the baseline scenario and inspect Serenity reports

### Agent Context

The agent context update script must be run after this plan is populated so
technology choices are copied correctly into the Copilot guidance file.

## Complexity Tracking

No constitution violations require justification. The plan intentionally avoids
extra abstractions, hidden state mutation, or unsupported endpoint assumptions.
