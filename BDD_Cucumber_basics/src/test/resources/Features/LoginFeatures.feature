Feature: OrangeHRM Login Functionality
  Scenario: Login with valid credentials
    Given User is on the OrangeHRM login page
    When User enters valid username
    And User enters valid password
    And User clicks on the login button
    Then User should successfully login to OrangeHRM
