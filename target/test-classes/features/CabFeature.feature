Feature: Cabs search on MakeMyTrip

  Scenario: Search Delhi to Manali cab for Jul 23 2026 at 06:30 AM and compute lowest price
    Given I launch MakeMyTrip
    And I close the initial popups
    When I open Cabs and search from "Delhi" to "Manali" for "Jul 23 2026" at "06:30 AM"
    And I apply SUV filter and compute the lowest cab price
    Then the cab search flow completes