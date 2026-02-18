@hotels @stepwise
Feature: Hotels search and adult count capture (Stepwise)
  As a user
  I want to search hotels in Manali for a date range
  So that I can capture all adult count options from the guest selector

  # STEP 1: Launch and stabilize the browser environment
  @hotel_step1
  Scenario: Launch MakeMyTrip and close popups
    Given I launch MMT in browser
    And I close the initial login if visible

  # STEP 2: Navigate to the Hotels section
  @hotel_step2
  Scenario: Open Hotels from top navigation
    When I click on the Hotels tab
    Then the Hotels search form should be visible

  # STEP 3: Enter location and dates
  @hotel_step3
  Scenario Outline: Search Hotels in a city with a date range
    When I enter the city as "<city>"
    And I open the check-in calendar and select "<checkIn>"
    # Note: select_calendar_date handles the 'next month' logic from your previous file
    And I open the check-in calendar and select "<checkOut>"
    Then the Hotels search form should be visible

    Examples:
      | city   | checkIn          | checkOut         |
      | Manali | Fri Jul 24 2026  | Mon Jul 27 2026  |

  # STEP 4: Interact with the Guest Selector
  @hotel_step4
  Scenario: Open the Guests & Rooms selector
    When I open the Guests & Rooms selector

  # STEP 5: Data Extraction logic (List capture)
  @hotel_step5
  Scenario: Capture all Adult count options and print them
    When I extract all visible Adult count options from the dropdown/stepper
    Then I display the Adult counts list in the test logs

  # STEP 6: Finalize selection and perform search
  @hotel_step6
  Scenario: Apply Adults selection and search Hotels
    When I select a valid number of Adults (e.g., 2)
    And I apply the selection
    And I click the Search button
    Then the Hotels results page should load successfully