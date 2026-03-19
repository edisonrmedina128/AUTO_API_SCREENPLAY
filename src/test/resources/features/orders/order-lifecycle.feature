Feature: Order lifecycle validation
  As a kitchen operator
  I want to validate that a mixed order enters preparation
  So that I can trust the workflow from sign-in to active work

  @order-lifecycle @api @workshop
  Scenario: A mixed order moves from pending to in preparation
    Given the operator signs in with workshop credentials
    When the operator submits the mixed order
    Then the order request is accepted with preparation work
    When the operator discovers the created order in the station workload
    Then the created order is visible in the expected station queues
    And the created order status is "PENDING"
    When the operator starts the first discovered task
    Then the selected task is marked as "IN_PREPARATION"
    And the created order status is "IN_PREPARATION"
