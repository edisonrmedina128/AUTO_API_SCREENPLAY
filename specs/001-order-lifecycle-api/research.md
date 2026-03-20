# Research: Baseline Order Lifecycle Validation

## Decision 1: Use the public login endpoint plus protected order/task endpoints

- **Decision**: The scenario will use `POST /api/auth/login`, `POST /api/orders`,
  `GET /api/tasks/station/{station}`, `PATCH /api/tasks/{id}/start`, and
  `GET /api/orders/{orderId}/status`.
- **Rationale**: These are the public operations needed to prove one coherent
  lifecycle from authentication to active preparation. They align with the
  workshop rule that repeated supported verbs are acceptable when full CRUD is
  not available.
- **Alternatives considered**:
  - Include `POST /api/auth/register`: rejected because the clarified flow uses a
    seeded operator account and registration would add avoidable variability.
  - Include `POST /api/orders/{orderId}/invoice`: rejected for the baseline
    scenario because it returns `202 Accepted` without a follow-up public result
    that strengthens the core lifecycle proof.

## Decision 2: Treat the order as the anchor resource and derive `orderId` from task queries

- **Decision**: The order remains the anchor of the business flow, but the
  automation will discover `orderId` by querying station tasks and matching the
  stable table number and expected products.
- **Rationale**: `CreateOrderResponse` exposes `tableNumber`, `tasksCreated`, and
  `message`, but not `orderId`. `TaskResponse` exposes both `id` and `orderId`,
  so the task list is the only public source for linking creation to subsequent
  order-status checks.
- **Alternatives considered**:
  - Assume `POST /api/orders` returns `orderId`: rejected because the contract
    does not support it.
  - Read `orderId` from the database: rejected because the constitution forbids
    hidden internal hooks and non-public assertions.

## Decision 3: Reuse the seeded operator account from the backend test profile

- **Decision**: Start the target service with the `test` profile and sign in
  using `jdoe@example.com` and `abc123`.
- **Rationale**: `TestAuthDataConfig` seeds a stable user only for the `test`
  profile, which makes the scenario deterministic and avoids per-run account
  registration.
- **Alternatives considered**:
  - Register a new user in the scenario: rejected because it adds extra setup
    noise and duplicates behavior already covered by the backend.
  - Depend on a manually managed account outside the profile: rejected because it
    increases workshop setup drift.

## Decision 4: Use one stable mixed-order fixture that activates more than one station

- **Decision**: The baseline fixture will use a single table number and two
  products: `Coca Cola` (`DRINK`) and `Pizza` (`HOT_DISH`).
- **Rationale**: This proves task fan-out across multiple stations while keeping
  assertions simple. The backend integration tests already demonstrate these
  product types and station mappings.
- **Alternatives considered**:
  - Add a third cold-dish product: rejected for baseline scope because two
    stations are sufficient to prove task distribution.
  - Generate random products and tables: rejected because stable fixtures are
    easier to reason about and report on.

## Decision 5: Store scenario state in actor memory, not in static variables

- **Decision**: Share token, table number, discovered `orderId`, station tasks,
  and selected task ID through Screenplay actor memory keys.
- **Rationale**: One end-to-end scenario needs state sharing, but it must remain
  scoped to the scenario to preserve determinism and future parallel safety.
- **Alternatives considered**:
  - Static holders or singleton caches: rejected because they risk state leakage
    across runs.
  - Parsing the same response repeatedly in step definitions: rejected because it
    would duplicate logic and weaken Screenplay separation.

## Decision 6: Externalize API configuration through properties and Serenity config

- **Decision**: Keep `api.base.url`, operator credentials, and optional timeouts
  in environment-specific properties under `src/test/resources/config`, and wire
  them into `serenity.conf` and a small `EnvironmentConfig` helper.
- **Rationale**: This keeps the suite portable across local and CI runs without
  scattering environment conditionals through tasks or steps.
- **Alternatives considered**:
  - Hard-code `http://localhost:8080`: rejected because it breaks shared workshop
    and CI execution.
  - Read configuration only from environment variables: rejected because a simple
    properties-backed approach is easier to explain in a workshop.

## Decision 7: Keep Serenity reporting high-signal and business-oriented

- **Decision**: Use one feature with one scenario, business-level step text, and
  assertions that highlight login success, order acknowledgement, station-task
  visibility, task start, and order-status progression.
- **Rationale**: The constitution requires business-readable evidence and
  explicit observable outcomes. A compact scenario makes failures obvious in the
  Serenity report.
- **Alternatives considered**:
  - Add multiple technical verification scenarios first: rejected because the
    workshop asks for one coherent lifecycle baseline.
  - Log every payload in every step: rejected because it reduces report signal.
