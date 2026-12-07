
Feature: User Authentication
  @TC01
  Scenario: TC01 - Register a new user
    Given the user is on the signup login page
    When the user enters a new name and email address
    And the user submits the signup form
    Then the account information form should be visible
    When the user fills in all required account information
    And the user creates the account
    Then the account should be created successfully
  @TC02
  Scenario: TC02 - Login with correct email and password
    Given the user is on the signup login page
    When the user logs in with valid email and password
    Then the user should be logged in successfully
  @TC03
  Scenario: TC03 - Login with incorrect email and password
    Given the user is on the signup login page
    When the user logs in with incorrect email and password
    Then the incorrect login error message should be displayed
  @TC04
  Scenario: TC04 - Logout user
    Given the user is logged in
    When the user clicks the logout button
    Then the user should be redirected to the login page
@TC05
  Scenario: TC05 - Register with an existing email
    Given the user is on the signup login page
    When the user enters a name and an already registered email
    And the user submits the signup form
    Then the existing email error message should be displayed
