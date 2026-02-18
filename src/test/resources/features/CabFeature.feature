@cabs @stepwise
Feature: Cabs search on MakeMyTrip (Stepwise)
  As a user
  I want to search one-way outstation cabs from Delhi to Manali
  So that I can apply SUV filter and compute the lowest price

  @cabs_step1
  Scenario: Launch and dismiss initial popups
    Given I launch MakeMyTrip in a desktop browser
    And I wait for the home page to load completely
    And I close the initial login or minimize popups if visible

  @cabs_step2
  Scenario: Open the Cabs tab
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the Cabs tab
    Then the Cabs form should be visible

  @cabs_step3
  Scenario Outline: Enter source and destination for cabs
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the Cabs tab
    And I enter pickup city "<fromCity>"
    And I enter drop city "<toCity>"

    Examples:
      | fromCity | toCity |
      | Delhi    | Manali |

  @cabs_step4
  Scenario: Select pickup date and time
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the Cabs tab
    And I enter pickup city "Delhi"
    And I enter drop city "Manali"
    And I select pickup date with caption "July 2026" and aria "Jul 23 2026"
    And I select pickup time "06:30 AM"

  @cabs_step5
  Scenario: Search cabs
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the Cabs tab
    And I enter pickup city "Delhi"
    And I enter drop city "Manali"
    And I select pickup date with caption "July 2026" and aria "Jul 23 2026"
    And I select pickup time "06:30 AM"
    And I click Search on cabs
    Then cab results should load

  @cabs_step6
  Scenario: Filter by SUV
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the Cabs tab
    And I enter pickup city "Delhi"
    And I enter drop city "Manali"
    And I select pickup date with caption "July 2026" and aria "Jul 23 2026"
    And I select pickup time "06:30 AM"
    And I click Search on cabs
    Then cab results should load
    When I apply SUV filter on cabs

  @cabs_step7
  Scenario: Compute lowest SUV price
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the Cabs tab
    And I enter pickup city "Delhi"
    And I enter drop city "Manali"
    And I select pickup date with caption "July 2026" and aria "Jul 23 2026"
    And I select pickup time "06:30 AM"
    And I click Search on cabs
    And I apply SUV filter on cabs
    And I compute the lowest cab price
    Then print the lowest cab price