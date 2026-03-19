# Data Model: Baseline Order Lifecycle Validation

## Overview

The automation suite models only the data required to drive and verify the
public order lifecycle flow. It does not mirror the full backend domain.

## Entities

### 1. SeededOperatorCredentials

- **Purpose**: Authenticate the workshop actor against the target service.
- **Fields**:
  - `identifier` (string, required) — seeded email or username used for login
  - `password` (string, required) — seeded password for repeatable execution
- **Validation rules**:
  - Both fields must be present before the scenario starts
  - Credentials are loaded from environment-aware configuration, not hard-coded
    in step definitions

### 2. AuthenticationSession

- **Purpose**: Store the authentication result used for protected calls.
- **Fields**:
  - `token` (string, required after login)
  - `authenticatedAt` (timestamp, optional)
- **Validation rules**:
  - `token` must be non-empty after successful sign-in
  - Protected operations cannot execute until a token has been stored

### 3. MixedOrderFixture

- **Purpose**: Represent the stable order request used by the baseline flow.
- **Fields**:
  - `tableNumber` (string, required)
  - `products` (list of `OrderProductFixture`, required, minimum size 2)
  - `expectedStations` (list of station names, derived)
  - `expectedTaskCount` (integer, derived)
- **Validation rules**:
  - `tableNumber` must be non-empty
  - `products` must contain at least one `DRINK` and one `HOT_DISH`
  - `expectedTaskCount` must match the number of stations represented in the
    product mix

### 4. OrderProductFixture

- **Purpose**: Define one product sent in the order creation request.
- **Fields**:
  - `name` (string, required)
  - `type` (enum, required: `DRINK`, `HOT_DISH`, `COLD_DISH`)
- **Validation rules**:
  - `name` must be non-empty
  - `type` must be one of the public product types accepted by the service

### 5. CreateOrderAcknowledgement

- **Purpose**: Capture the public acknowledgement returned after order creation.
- **Fields**:
  - `tableNumber` (string, required)
  - `tasksCreated` (integer, required)
  - `message` (string, required)
- **Validation rules**:
  - `tableNumber` must match the submitted fixture
  - `tasksCreated` must match the expected station count
  - `message` must be present as visible confirmation of acceptance

### 6. StationTaskSnapshot

- **Purpose**: Represent one task returned by a station query or start action.
- **Fields**:
  - `id` (long, required)
  - `orderId` (long, required)
  - `station` (string, required)
  - `tableNumber` (string, required)
  - `products` (list of product name/type maps, required)
  - `createdAt` (timestamp, required)
  - `status` (enum-like string, required: `PENDING`, `IN_PREPARATION`,
    `COMPLETED`)
  - `startedAt` (timestamp, optional)
  - `completedAt` (timestamp, optional)
- **Validation rules**:
  - `orderId` is the public key used to transition from task discovery to order
    status checks
  - `station` must belong to the expected stations for the mixed order
  - `status` must become `IN_PREPARATION` after the public start action

### 7. OrderStatusSnapshot

- **Purpose**: Represent the visible order status returned by the service.
- **Fields**:
  - `orderId` (string, required)
  - `status` (string, required: `PENDING`, `IN_PREPARATION`, `COMPLETED`)
- **Validation rules**:
  - Initial status for a newly created order must be `PENDING`
  - After one task starts, status must become `IN_PREPARATION`

### 8. ScenarioState

- **Purpose**: Store cross-step state inside actor memory for one scenario run.
- **Fields**:
  - `authSession`
  - `orderFixture`
  - `createOrderAcknowledgement`
  - `discoveredOrderId`
  - `stationTasksByStation`
  - `selectedTaskId`
  - `latestOrderStatus`
- **Validation rules**:
  - Memory keys must be initialized per scenario
  - No value may persist across scenarios outside the actor scope

## Relationships

- `SeededOperatorCredentials` creates one `AuthenticationSession`
- `MixedOrderFixture` contains many `OrderProductFixture`
- `CreateOrderAcknowledgement` confirms submission of one `MixedOrderFixture`
- Many `StationTaskSnapshot` records may relate to one discovered `orderId`
- One `OrderStatusSnapshot` reflects the aggregate state of those task snapshots
- `ScenarioState` aggregates all of the above for one scenario execution

## State Transitions

### StationTaskSnapshot.status

```text
PENDING -> IN_PREPARATION
```

- Transition trigger: `PATCH /api/tasks/{id}/start`
- Publicly verified by:
  - `status == IN_PREPARATION`
  - `startedAt` is populated

### OrderStatusSnapshot.status

```text
PENDING -> IN_PREPARATION
```

- Initial public state after order creation: `PENDING`
- Transition trigger: at least one discovered task is started through the public
  API
- Publicly verified by:
  - `GET /api/orders/{orderId}/status` before start returns `PENDING`
  - the same endpoint after start returns `IN_PREPARATION`

## Notes

- Final completion is intentionally out of baseline scope because the public API
  under test does not expose a workshop-safe completion transition for the whole
  lifecycle.
- `orderId` is not available from the create-order acknowledgement and must be
  discovered from station tasks.
