Feature: OrangeHRM Login

  As a user of OrangeHRM
  I want to log in with valid or invalid credentials
  So that I can access or be denied access to the dashboard

  Background:
    Given the user is on the OrangeHRM login page

  @smoke @login
  Scenario: Successful login with valid credentials
    When the user logs in with username "Admin" and password "admin123"
    Then the user should be redirected to the dashboard

  @regression @login
  Scenario Outline: Unsuccessful login with invalid credentials
    When the user logs in with username "<username>" and password "<password>"
    Then an error message "<expectedError>" should be displayed

    Examples:
      | username     | password    | expectedError         |
      | WrongUser    | admin123    | Invalid credentials   |
      | Admin        | wrongPass   | Invalid credentials   |
