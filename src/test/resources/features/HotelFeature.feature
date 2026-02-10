Feature: Hotels search on MakeMyTrip

  Scenario: Search hotels in Manali for 24 Jul 2026 to 27 Jul 2026 and capture adult count
    Given I launch MakeMyTrip
    And I close the initial popups
    When I search Hotels in "Manali" with check-in "Fri Jul 24 2026" and check-out "Mon Jul 27 2026"
    And I capture adult count and apply
    Then the hotels flow completes