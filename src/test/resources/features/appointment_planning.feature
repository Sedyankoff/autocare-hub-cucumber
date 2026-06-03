Feature: Appointment planning
  Administrator plans appointment after accepted offer.
  System prevents invalid role, missing data and overlapping appointments.

  Scenario: Administrator plans valid appointment
    Given there is a repair request ready for planning
    When the administrator plans appointment with mechanic "Ivan Petrov" on "2026-06-15" at "10:00" in "Lift 1"
    Then the appointment should be planned
    And the assigned mechanic should be "Ivan Petrov"

  Scenario: Mechanic cannot plan appointment
    Given there is a repair request ready for planning
    When the mechanic plans appointment with mechanic "Ivan Petrov" on "2026-06-15" at "10:00" in "Lift 1"
    Then the appointment operation should fail with message "Only administrator can plan appointment"

  Scenario: Appointment cannot be planned without accepted offer
    Given there is a repair request without accepted offer
    When the administrator plans appointment with mechanic "Ivan Petrov" on "2026-06-15" at "10:00" in "Lift 1"
    Then the appointment operation should fail with message "Appointment can be planned only after accepted offer"

  Scenario: Appointment cannot be planned without mechanic
    Given there is a repair request ready for planning
    When the administrator plans appointment with mechanic "" on "2026-06-15" at "10:00" in "Lift 1"
    Then the appointment operation should fail with message "Mechanic is required"

  Scenario: Appointment cannot overlap for same mechanic
    Given there is a repair request ready for planning
    And mechanic "Ivan Petrov" is already booked on "2026-06-15" at "10:00"
    When the administrator plans appointment with mechanic "Ivan Petrov" on "2026-06-15" at "10:00" in "Lift 2"
    Then the appointment operation should fail with message "Mechanic already has appointment in this time slot"

  Scenario: Appointment cannot be planned without service place
    Given there is a repair request ready for planning
    When the administrator plans appointment with mechanic "Ivan Petrov" on "2026-06-15" at "10:00" in ""
    Then the appointment operation should fail with message "Service place is required"
