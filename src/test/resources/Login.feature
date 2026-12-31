
Feature: VWO Login Functionality

  Background:
    Given I am on the vwo login page

  @Positive
  Scenario: Verify login with valid credentials
    When I login with valid credentials
    Then I should be redirected to dashboard
    And I should see the expected workspace name

  @Negative
  Scenario: Verify login with invalid password
    When I login with invalid password
    Then I should remain on the login page
    And I should see the appropriate error message

  @Negative
  Scenario: Verify login with invalid username
    When I login with invalid username
    Then I should remain on the login page
    And I should see the appropriate error message
