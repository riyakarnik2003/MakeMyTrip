@giftcards @stepwise
Feature: Giftcards email validation (Stepwise)
  As a user
  I want to open Gift Cards and validate email field errors
  So that I can ensure proper form validation and successful submission
 
  # STEP 1: Launch and stabilize
  @gift_step1
  Scenario: Launch MakeMyTrip and close popups
    Given I launch MakeMyTrip
    And I close the initial login
    And I accept or dismiss any cookie
 
  # STEP 2: Open Gift Cards from More menu
  @gift_step2
  Scenario: Navigate to Gift Cards via More menu
    Given I launch MakeMyTrip in a desktop browser and close popups
    When I open the More top menu
    And I click on Gift Cards
    Then the Gift Cards landing page should be visible
 
  # STEP 3: Select Group Gifting category
  @gift_step3
  Scenario: Select Group Gifting in Gift Cards
    Given I am on the Gift Cards landing page
    When I click on Gifting Banner
    Then the Group Gifting form should be visible
 
  # STEP 4: Fill card details with invalid email and capture error
  @gift_step4
  Scenario Outline: Validate error for invalid email
    Given I am on the Group Gifting form
    And I fill the recipient name as "<recipientName>"
    And I fill the recipient phone as "<phoneNumber>"
    And I fill the recipient email as "<invalidEmail>"
    And I attempt to proceed the form
    Then I should see an error tooltip near email field
    And I capture and print the email error message in the logs
 
    Examples:
      | recipientName | invalidEmail | phoneNumber |
      | Test User     | invalid@domain | 1234567890 |
      | QA User       | abc#mail.com  | 2345577890 |
 
  # STEP 5: Submit with a valid email (happy path)
  @gift_step5
  Scenario Outline: Submit Group Gifting with a valid email
    Given I am on the Group Gifting form
    And I fill the recipient name as "<recipientName>"
    And I fill the recipient phone as "<phoneNumber>"
    And I fill the recipient email as "<validEmail>"
    And I submit the form
    Then I should see the next step or success state (e.g., preview or payment)
 
    Examples:
      | recipientName | validEmail           |  phoneNumber |
      | Test User     | test.user@mmtmail.com| 1234567890 |
