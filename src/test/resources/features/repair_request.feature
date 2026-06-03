Feature: Create repair request
  The client can create a repair request for a vehicle.
  The system validates role and required input data.

  Scenario: Client creates valid repair request
    Given the current user is a client
    When the user creates a repair request for vehicle "CA1234AA" with description "Noise from brakes" and preferred date "2026-06-10"
    Then the repair request should be created
    And the repair request status should be "NEW"

  Scenario: Administrator creates repair request for client
    Given the current user is an administrator
    When the user creates a repair request for vehicle "CB7777CC" with description "Annual technical inspection" and preferred date "2026-06-11"
    Then the repair request should be created
    And the repair request status should be "NEW"

  Scenario: Mechanic cannot create repair request
    Given the current user is a mechanic
    When the user creates a repair request for vehicle "CA1234AA" with description "Oil leak" and preferred date "2026-06-10"
    Then the repair request should not be created
    And the request error should be "Only client or administrator can create repair request"

  Scenario: Request cannot be created without vehicle plate
    Given the current user is a client
    When the user creates a repair request for vehicle "" with description "Engine problem" and preferred date "2026-06-10"
    Then the repair request should not be created
    And the request error should be "Vehicle plate is required"

  Scenario: Request cannot be created without problem description
    Given the current user is a client
    When the user creates a repair request for vehicle "CA1234AA" with description "" and preferred date "2026-06-10"
    Then the repair request should not be created
    And the request error should be "Problem description is required"
