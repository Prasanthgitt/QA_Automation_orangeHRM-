Feature: PIM Employee Management

  As an Admin
  I want to add and search for employees in the PIM module
  So that employee records are correctly maintained

  Background:
    Given the user is on the OrangeHRM login page
    And the user logs in with username "Admin" and password "admin123"

  @regression @pim
  Scenario: Add a new employee and verify it was saved
    When the user navigates to the PIM module
    And adds a new employee with first name "John" and last name "Tester"
    Then the employee record should show the name "John Tester"

  @regression @pim
  Scenario: Search for an existing employee by name
    When the user navigates to the PIM module
    And searches for an employee named "John"
    Then the employee should appear in the search results
