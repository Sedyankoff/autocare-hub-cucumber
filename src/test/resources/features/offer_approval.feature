Feature: Offer and approval
  Mechanic or administrator can create an offer.
  Client can accept or reject the created offer.

  Scenario: Mechanic creates valid offer
    Given there is a new repair request
    When a mechanic creates an offer with price 250.00 BGN
    Then the offer price should be 250.00 BGN
    And the offer status should be "OFFER_CREATED"

  Scenario: Administrator creates valid offer
    Given there is a new repair request
    When an administrator creates an offer with price 320.00 BGN
    Then the offer price should be 320.00 BGN
    And the offer status should be "OFFER_CREATED"

  Scenario: Client cannot create offer
    Given there is a new repair request
    When a client creates an offer with price 200.00 BGN
    Then the offer operation should fail with message "Only mechanic or administrator can create offer"

  Scenario: Offer cannot have zero price
    Given there is a new repair request
    When a mechanic creates an offer with price 0.00 BGN
    Then the offer operation should fail with message "Offer price must be positive"

  Scenario: Client accepts created offer
    Given there is a repair request with created offer of 250.00 BGN
    When the client accepts the offer
    Then the offer status should be "OFFER_ACCEPTED"

  Scenario: Client rejects created offer
    Given there is a repair request with created offer of 250.00 BGN
    When the client rejects the offer
    Then the offer status should be "OFFER_REJECTED"

  Scenario: Mechanic cannot accept client offer
    Given there is a repair request with created offer of 250.00 BGN
    When a mechanic accepts the offer
    Then the offer operation should fail with message "Only client can accept offer"

  Scenario: Accepted offer cannot be accepted again
    Given there is a repair request with accepted offer
    When the client accepts the offer
    Then the offer operation should fail with message "Only created offer can be accepted"
