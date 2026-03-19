<!--
Sync Impact Report
Version change: template/unversioned -> 1.0.0
Modified principles:
- Template Principle Slot 1 -> I. Business-Readable Gherkin
- Template Principle Slot 2 -> II. Independent and Deterministic Scenarios
- Template Principle Slot 3 -> III. Clear Screenplay Responsibilities
- Template Principle Slot 4 -> IV. Explicit Observable Assertions
- Template Principle Slot 5 -> V. Maintainable Data, Configuration, and Reporting
Added sections:
- Automation Architecture Standards
- Delivery Workflow & Quality Gates
Removed sections:
- None
Templates requiring updates:
- ✅ .specify/templates/plan-template.md
- ✅ .specify/templates/spec-template.md
- ✅ .specify/templates/tasks-template.md
Follow-up TODOs:
- None
-->
# AUTO_API_SCREENPLAY Constitution

## Core Principles

### I. Business-Readable Gherkin
All feature files MUST express scenarios in business language that a
non-technical stakeholder can review without translating implementation details.
Given/When/Then steps MUST describe domain intent, API behavior, and
user-visible outcomes rather than HTTP client internals, JSON path mechanics, or
framework-specific hooks. Step wording MUST stay stable when the technical
implementation changes but the business rule does not. Rationale: readable
Gherkin keeps the suite aligned with product behavior and protects it from churn
caused by refactors.

### II. Independent and Deterministic Scenarios
Each scenario MUST be executable in isolation, with its own setup and teardown
strategy, deterministic data, and no dependency on execution order or mutable
shared state. Scenarios MUST control time, identities, and environment-sensitive
inputs through explicit fixtures, generated test data, or approved test doubles.
Flaky behavior caused by shared data, hidden retries, or cross-scenario coupling
is a constitutional defect and MUST be fixed before merging. Rationale: API
automation only remains trustworthy when the same inputs produce the same
observable results in every environment.

### III. Clear Screenplay Responsibilities
Screenplay layers MUST preserve a single responsibility: abilities configure
access to the API, tasks model reusable business actions, interactions
encapsulate low-level technical calls, and questions read observable outcomes.
Business rules MUST NOT be hidden inside step definitions, hooks, or ad hoc REST
helper code. Reuse MUST be achieved by extracting composable tasks and questions
rather than copying step logic between scenarios. Rationale: clear boundaries
keep the automation suite understandable, scalable, and safe to extend.

### IV. Explicit Observable Assertions
Every scenario MUST assert observable business outcomes explicitly. Assertions
MUST verify response semantics, state transitions, error contracts, or externally
visible side effects that matter to the behavior under test. Assertions MUST NOT
rely on implementation-coupled details such as private field ordering,
incidental logging, framework internals, or hidden intermediate calls unless
those details are themselves part of the public contract. Rationale: explicit
outcome-based checks produce trustworthy evidence and prevent brittle tests that
fail for non-business reasons.

### V. Maintainable Data, Configuration, and Reporting
Test data MUST be owned by the suite through builders, factories, fixtures, or
versioned resource files that make intent obvious and cleanup practical.
Environment differences MUST be handled through configuration profiles,
properties, or secrets injection, never through hard-coded endpoints,
credentials, or conditional logic scattered across steps. Serenity reports MUST
remain high-signal: scenario names, step descriptions, evidence, and tags MUST
help a reviewer understand coverage, failures, and business impact without
reading source code. Rationale: maintainability depends on controlled data,
predictable configuration, and reporting that turns execution into actionable
feedback.

## Automation Architecture Standards

The automation stack for this project is Java with Gradle, Serenity BDD,
Cucumber, and Screenplay REST. New work MUST follow the established layering and
repository conventions for `src/test/java` and `src/test/resources`.

Feature files MUST remain the primary executable specification. Step definitions
MUST delegate to Screenplay actors, tasks, questions, and assertions rather than
embedding request construction or parsing logic inline.

Shared API request logic MUST be centralized in reusable interactions or tasks.
Response extraction helpers MUST be encapsulated behind well-named questions so
business scenarios read at the intent level.

Configuration MUST be environment-based and externally overrideable. Any new
environment variable, property, or profile MUST be documented in the relevant
setup guidance and represented consistently across local and CI execution.

## Delivery Workflow & Quality Gates

Every change that adds or modifies coverage MUST start by updating or adding the
relevant business-facing Gherkin scenario. Scenario reviews MUST confirm that
each acceptance flow can be understood without framework knowledge and that each
scenario validates an observable outcome.

Implementation plans and task breakdowns MUST include work for deterministic
data setup, reusable Screenplay components, explicit assertions, and Serenity
reporting quality when those concerns are affected.

Before merge, contributors MUST review failures for brittleness indicators,
including timing dependencies, shared-state leakage, opaque assertions, and
duplicated REST call logic. A change is not complete while such debt is knowingly
introduced.

Pull requests MUST explain any intentional test gaps, environment assumptions,
or reporting limitations. Temporary exceptions require a documented follow-up
task and an owner.

## Governance

This constitution overrides conflicting local conventions for automation design,
planning, and review within this repository.

Amendments MUST be proposed in writing, include the impacted principles or
sections, describe the migration or template sync required, and be approved by
the maintainers responsible for the automation suite. Every accepted amendment
MUST update the Sync Impact Report at the top of this file and any affected
templates before the amendment is considered complete.

Versioning follows semantic versioning for governance:

- MAJOR for removing a principle, weakening a mandatory rule, or redefining
  compliance expectations in a backward-incompatible way.
- MINOR for adding a new principle or materially expanding mandatory guidance or
  review gates.
- PATCH for clarifications, wording improvements, or non-semantic refinements
  that do not change compliance expectations.

Compliance review is mandatory for every plan, specification, task list, and
pull request that affects automation behavior. Reviewers MUST verify
business-readable Gherkin, independent deterministic scenarios, clear Screenplay
separation, explicit observable assertions, and maintainable
data/configuration/reporting before approval.

**Version**: 1.0.0 | **Ratified**: 2026-03-19 | **Last Amended**: 2026-03-19
