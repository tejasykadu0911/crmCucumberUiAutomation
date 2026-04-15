Feature: Login feature

  @smoke
  Scenario: Verify login page title
    Given  Login page url
    When  Login into CRM application
    Then  verify title of page
    And exit the application