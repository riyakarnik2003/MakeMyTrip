Feature: Giftcards email validation

  Scenario: Validate error for invalid email and then submit a valid email
    Given I launch MakeMyTrip
    And I close the initial popups
    And I complete the cab search workflow
    When I open Giftcards from More menu
    And I validate invalid email error and then submit a valid one
    Then the giftcards flow completes