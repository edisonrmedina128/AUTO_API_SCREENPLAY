---

description: "Task list template for feature implementation"
---

# Tasks: [FEATURE NAME]

**Input**: Design documents from `/specs/[###-feature-name]/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: In this automation project, test work is usually the feature itself.
Include scenario, Screenplay, and reporting tasks whenever the feature changes
coverage expectations or executable behavior.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- Java sources: `src/test/java/[package]/`
- Feature files and test data: `src/test/resources/features/`,
  `src/test/resources/testdata/`
- Build and environment config: `build.gradle[.kts]`, `gradle.properties`,
  `serenity.conf` or `serenity.properties`
- Common Screenplay folders typically include `tasks/`, `interactions/`,
  `questions/`, `abilities/`, `stepdefinitions/`, and `runners/`

<!-- 
  ============================================================================
  IMPORTANT: The tasks below are SAMPLE TASKS for illustration purposes only.
  
  The /speckit.tasks command MUST replace these with actual tasks based on:
  - User stories from spec.md (with their priorities P1, P2, P3...)
  - Feature requirements from plan.md
  - Entities from data-model.md
  - Endpoints from contracts/
  
  Tasks MUST be organized by user story so each story can be:
  - Implemented independently
  - Tested independently
  - Delivered as an MVP increment
  
  DO NOT keep these sample tasks in the generated tasks.md file.
  ============================================================================
-->

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [ ] T001 Create or align `src/test/java` and `src/test/resources` structure per implementation plan
- [ ] T002 Configure Gradle dependencies for Serenity BDD, Cucumber, and Screenplay REST in `build.gradle[.kts]`
- [ ] T003 [P] Configure environment-based execution in `serenity.conf` or `serenity.properties`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

Examples of foundational tasks (adjust based on your project):

- [ ] T004 Create shared actor abilities and API session setup in `src/test/java/[package]/abilities/`
- [ ] T005 [P] Implement reusable low-level API interactions in `src/test/java/[package]/interactions/`
- [ ] T006 [P] Create shared questions and assertion helpers for observable outcomes in `src/test/java/[package]/questions/`
- [ ] T007 Build deterministic test data builders or fixtures in `src/test/java/[package]/models/` or `src/test/resources/testdata/`
- [ ] T008 Configure tags, evidence, and report conventions for Serenity output
- [ ] T009 Setup environment configuration management for local, QA, and CI execution

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - [Title] (Priority: P1) 🎯 MVP

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own with deterministic data and no dependency on other scenarios]

### Tests for User Story 1 ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation**

- [ ] T010 [US1] Author business-readable feature coverage in `src/test/resources/features/[name].feature`
- [ ] T011 [P] [US1] Implement step definitions in `src/test/java/[package]/stepdefinitions/[Name]StepDefinitions.java`
- [ ] T012 [P] [US1] Add explicit observable assertions via questions in `src/test/java/[package]/questions/[Name].java`

### Implementation for User Story 1

- [ ] T013 [P] [US1] Create reusable task(s) in `src/test/java/[package]/tasks/[Name].java`
- [ ] T014 [P] [US1] Add or update request/response models or fixtures in `src/test/java/[package]/models/` or `src/test/resources/testdata/`
- [ ] T015 [US1] Wire the scenario flow through Screenplay interactions and tasks without embedding business logic in step definitions
- [ ] T016 [US1] Externalize any new environment-specific configuration
- [ ] T017 [US1] Verify Serenity report readability, tags, and evidence for this story

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently

---

## Phase 4: User Story 2 - [Title] (Priority: P2)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own with deterministic data and no dependency on other scenarios]

### Tests for User Story 2 ⚠️

- [ ] T018 [US2] Author business-readable feature coverage in `src/test/resources/features/[name].feature`
- [ ] T019 [P] [US2] Implement step definitions in `src/test/java/[package]/stepdefinitions/[Name]StepDefinitions.java`
- [ ] T020 [P] [US2] Add explicit observable assertions via questions in `src/test/java/[package]/questions/[Name].java`

### Implementation for User Story 2

- [ ] T021 [P] [US2] Create reusable task(s) in `src/test/java/[package]/tasks/[Name].java`
- [ ] T022 [P] [US2] Add or update deterministic test data in `src/test/java/[package]/models/` or `src/test/resources/testdata/`
- [ ] T023 [US2] Implement the scenario flow through Screenplay components
- [ ] T024 [US2] Integrate with shared configuration and reporting conventions

**Checkpoint**: At this point, User Stories 1 AND 2 should both work independently

---

## Phase 5: User Story 3 - [Title] (Priority: P3)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own with deterministic data and no dependency on other scenarios]

### Tests for User Story 3 ⚠️

- [ ] T025 [US3] Author business-readable feature coverage in `src/test/resources/features/[name].feature`
- [ ] T026 [P] [US3] Implement step definitions in `src/test/java/[package]/stepdefinitions/[Name]StepDefinitions.java`
- [ ] T027 [P] [US3] Add explicit observable assertions via questions in `src/test/java/[package]/questions/[Name].java`

### Implementation for User Story 3

- [ ] T028 [P] [US3] Create reusable task(s) in `src/test/java/[package]/tasks/[Name].java`
- [ ] T029 [P] [US3] Add or update deterministic test data in `src/test/java/[package]/models/` or `src/test/resources/testdata/`
- [ ] T030 [US3] Implement the scenario flow through Screenplay components
- [ ] T031 [US3] Integrate with shared configuration and reporting conventions

**Checkpoint**: All user stories should now be independently functional

---

[Add more user story phases as needed, following the same pattern]

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] TXXX [P] Documentation updates in docs/
- [ ] TXXX Code cleanup and Screenplay refactoring
- [ ] TXXX Remove duplicated request logic or brittle assertions across stories
- [ ] TXXX [P] Improve shared test data builders or fixtures
- [ ] TXXX [P] Review Serenity reports for readability and failure diagnostics
- [ ] TXXX Run Gradle and Serenity verification from quickstart.md

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
  - User stories can then proceed in parallel (if staffed)
  - Or sequentially in priority order (P1 → P2 → P3)
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No dependencies on other stories
- **User Story 2 (P2)**: Can start after Foundational (Phase 2) - May integrate with US1 but should be independently testable
- **User Story 3 (P3)**: Can start after Foundational (Phase 2) - May integrate with US1/US2 but should be independently testable

### Within Each User Story

- Business-readable Gherkin MUST be written and fail before implementation is considered complete
- Questions and assertions before final scenario wiring
- Shared interactions before story-specific task composition
- Core implementation before reporting polish
- Story complete before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- All Foundational tasks marked [P] can run in parallel (within Phase 2)
- Once Foundational phase completes, all user stories can start in parallel (if team capacity allows)
- All tests for a user story marked [P] can run in parallel
- Models within a story marked [P] can run in parallel
- Different user stories can be worked on in parallel by different team members

---

## Parallel Example: User Story 1

```bash
# Launch all tests for User Story 1 together (if tests requested):
Task: "Author business-readable feature coverage in src/test/resources/features/[name].feature"
Task: "Add explicit observable assertions via questions in src/test/java/[package]/questions/[Name].java"

# Launch all Screenplay components for User Story 1 together:
Task: "Create reusable task in src/test/java/[package]/tasks/[Name].java"
Task: "Add deterministic test data in src/test/resources/testdata/[name].json"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL - blocks all stories)
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Test User Story 1 independently
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Test independently → Deploy/Demo (MVP!)
3. Add User Story 2 → Test independently → Deploy/Demo
4. Add User Story 3 → Test independently → Deploy/Demo
5. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1
   - Developer B: User Story 2
   - Developer C: User Story 3
3. Stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Verify scenarios assert explicit observable outcomes
- Keep step definitions thin; business logic belongs in Screenplay components
- Externalize environment configuration instead of hard-coding endpoints or credentials
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, same file conflicts, cross-story dependencies that break independence
