# Tasks: Baseline Order Lifecycle Validation

**Input**: Design documents from `/specs/001-order-lifecycle-api/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: In this automation project, the automated scenario is the feature itself. Include Gherkin, Screenplay REST, and Serenity reporting tasks as part of implementation.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1)
- Include exact file paths in descriptions

## Path Conventions

- Java sources: `src/test/java/com/foodtech/automation/`
- Feature files and test data: `src/test/resources/features/`,
  `src/test/resources/testdata/`
- Build and environment config: `build.gradle`, `gradle.properties`,
  `serenity.conf`

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and baseline automation structure

- [X] T001 Create the Java test package structure under `src/test/java/com/foodtech/automation/{abilities,hooks,interactions,models/requests,models/responses,models/fixtures,questions,runners,stepdefinitions,tasks,utils}`
- [X] T002 Configure Java 17, Serenity BDD, Cucumber JVM, Serenity Screenplay REST, Rest Assured, Jackson, JUnit 5, and AssertJ dependencies in `build.gradle`
- [X] T003 [P] Add Gradle execution defaults for Serenity report aggregation in `build.gradle`
- [X] T004 [P] Create `serenity.conf` with environment-aware base URL and report settings in `serenity.conf`
- [X] T005 [P] Create environment property files in `src/test/resources/config/application-local.properties` and `src/test/resources/config/application-ci.properties`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core building blocks required before the scenario can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [X] T006 Create environment configuration loader in `src/test/java/com/foodtech/automation/utils/EnvironmentConfig.java`
- [X] T007 [P] Define scenario memory keys in `src/test/java/com/foodtech/automation/utils/ScenarioMemoryKeys.java`
- [X] T008 [P] Implement API ability setup in `src/test/java/com/foodtech/automation/abilities/CallAnApi.java`
- [X] T009 [P] Implement token management ability in `src/test/java/com/foodtech/automation/abilities/UseAuthenticationToken.java`
- [X] T010 [P] Add scenario lifecycle hooks for actor setup and memory reset in `src/test/java/com/foodtech/automation/hooks/ScenarioHooks.java`
- [X] T011 [P] Create request/response models for login, order creation, task lookup, task start, and order status in `src/test/java/com/foodtech/automation/models/requests/` and `src/test/java/com/foodtech/automation/models/responses/`
- [X] T012 [P] Create deterministic fixture models and fixture loader support in `src/test/java/com/foodtech/automation/models/fixtures/` and `src/test/java/com/foodtech/automation/utils/TestDataFactory.java`
- [X] T013 Add seeded operator fixture in `src/test/resources/testdata/auth/seeded-operator.json`
- [X] T014 Add stable mixed-order fixture in `src/test/resources/testdata/orders/mixed-order.json`
- [X] T015 [P] Implement low-level interactions for `POST /api/auth/login`, `POST /api/orders`, `GET /api/tasks/station/{station}`, `PATCH /api/tasks/{id}/start`, and `GET /api/orders/{orderId}/status` in `src/test/java/com/foodtech/automation/interactions/`
- [X] T016 [P] Implement shared questions for authentication result, order acknowledgement, station task filtering, started task state, and order status in `src/test/java/com/foodtech/automation/questions/`

**Checkpoint**: Foundation ready - user story implementation can now begin

---

## Phase 3: User Story 1 - Validate an order entering preparation (Priority: P1) 🎯 MVP

**Goal**: Prove the workshop order lifecycle from sign-in to active preparation using only supported public operations

**Independent Test**: Run one scenario that signs in with the seeded operator, submits the mixed order fixture, discovers the order through station tasks, starts one task, and verifies the order status changes from `PENDING` to `IN_PREPARATION` without relying on any other scenario or direct data access.

### Tests for User Story 1 ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation**

- [X] T017 [US1] Author the business-readable lifecycle scenario in `src/test/resources/features/orders/order-lifecycle.feature`
- [X] T018 [P] [US1] Create the Serenity Cucumber runner in `src/test/java/com/foodtech/automation/runners/OrderLifecycleRunner.java`
- [X] T019 [P] [US1] Implement step definitions for sign-in, order submission, task discovery, task start, and order-status checks in `src/test/java/com/foodtech/automation/stepdefinitions/OrderLifecycleStepDefinitions.java`

### Implementation for User Story 1

- [X] T020 [P] [US1] Implement the sign-in task in `src/test/java/com/foodtech/automation/tasks/SignInAsSeededOperator.java`
- [X] T021 [P] [US1] Implement the mixed-order submission task in `src/test/java/com/foodtech/automation/tasks/SubmitMixedOrder.java`
- [X] T022 [P] [US1] Implement the task-discovery task that derives `orderId` from station tasks in `src/test/java/com/foodtech/automation/tasks/DiscoverOrderTasks.java`
- [X] T023 [P] [US1] Implement the task-start task in `src/test/java/com/foodtech/automation/tasks/BeginPreparationForFirstTask.java`
- [X] T024 [US1] Implement the lifecycle verification task for `PENDING -> IN_PREPARATION` in `src/test/java/com/foodtech/automation/tasks/CheckOrderLifecycle.java`
- [X] T025 [US1] Wire the scenario flow so step definitions delegate only to Screenplay tasks, questions, and abilities in `src/test/java/com/foodtech/automation/stepdefinitions/OrderLifecycleStepDefinitions.java`
- [X] T026 [US1] Add explicit assertions for login success, order acknowledgement, station visibility, started task state, and order status progression in `src/test/java/com/foodtech/automation/questions/`
- [X] T027 [US1] Configure Serenity tags, step descriptions, and failure evidence for the workshop scenario in `serenity.conf` and `src/test/resources/features/orders/order-lifecycle.feature`

**Checkpoint**: User Story 1 should now be fully functional and independently testable

---

## Phase 4: Polish & Cross-Cutting Concerns

**Purpose**: Finish documentation and execution guidance for maintainable delivery

- [X] T028 [P] Add README execution instructions for backend startup, environment selection, and Serenity report review in `README.md`
- [X] T029 Review and simplify duplicated request or assertion logic across `src/test/java/com/foodtech/automation/tasks/`, `interactions/`, and `questions/`
- [X] T030 [P] Run the baseline scenario from the quickstart flow and align any setup gaps in `specs/001-order-lifecycle-api/quickstart.md`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS User Story 1
- **User Story 1 (Phase 3)**: Depends on Foundational completion
- **Polish (Phase 4)**: Depends on User Story 1 completion

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - no dependencies on other stories

### Within User Story 1

- Gherkin and runner before scenario wiring
- Step definitions before final task orchestration
- Screenplay tasks depend on shared abilities, interactions, fixtures, and questions
- Assertions and reporting polish before final validation

### Parallel Opportunities

- T003-T005 can run in parallel after `build.gradle` exists
- T007-T016 can run in parallel once the base package structure is created
- T018-T023 can run in parallel after the foundational layer is ready
- T028 and T030 can run in parallel after the scenario passes

---

## Parallel Example: User Story 1

```bash
# Launch scenario scaffolding together:
Task: "Create the Serenity Cucumber runner in src/test/java/com/foodtech/automation/runners/OrderLifecycleRunner.java"
Task: "Implement step definitions in src/test/java/com/foodtech/automation/stepdefinitions/OrderLifecycleStepDefinitions.java"

# Launch Screenplay workflow components together:
Task: "Implement the sign-in task in src/test/java/com/foodtech/automation/tasks/SignInAsSeededOperator.java"
Task: "Implement the mixed-order submission task in src/test/java/com/foodtech/automation/tasks/SubmitMixedOrder.java"
Task: "Implement the task-discovery task in src/test/java/com/foodtech/automation/tasks/DiscoverOrderTasks.java"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Run the single workshop scenario and inspect Serenity evidence
5. Complete Phase 4 documentation and quickstart alignment

### Incremental Delivery

1. Setup the Gradle and Serenity skeleton
2. Add foundational Screenplay REST building blocks and deterministic fixtures
3. Deliver the end-to-end order lifecycle scenario
4. Finalize reporting and README execution guidance

### Parallel Team Strategy

With multiple developers:

1. Developer A: Setup and configuration (`build.gradle`, `serenity.conf`, resource properties)
2. Developer B: Foundational Screenplay abilities, interactions, and questions
3. Developer C: Scenario Gherkin, runner, step definitions, and README polish

---

## Notes

- All tasks follow the required checklist format with IDs and file paths
- The single P1 story is the suggested MVP scope
- Repeated supported reads are intentionally part of the design because `orderId` must be discovered from station tasks
- Keep step definitions thin and business-facing; HTTP mechanics belong in interactions and tasks
- Do not introduce database cleanup hooks or internal service shortcuts
