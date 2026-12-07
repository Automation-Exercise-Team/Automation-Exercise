Feature: Contact Us Form

  @TC06
  Scenario: TC06 - Contact Us Form
    Given the user opens the Contact Us page
    Then the Get In Touch section should be visible
    When the user fills the Contact Us form
    And the user uploads a file
    And the user submits the Contact Us form
    Then the confirmation alert should be accepted
    And the success message should be displayed
    And the Contact Us form should disappear
    And the Home button should be visible

  @TC07
  Scenario: TC07 - Verify Test Cases Page
    Given the user launches the application
    When the user clicks on the Test Cases button
    Then the user should be navigated to the Test Cases page successfully

  @TC10
  Scenario: TC10 - Verify Subscription in home page
    Given the user launches the application
    When the user scrolls down to the footer and sees the Subscription section
    And the user enters an email address and clicks the subscribe arrow button
    Then the subscription success message should be visible

  @TC25
  Scenario: TC25 - Verify Scroll Up using Arrow button and Scroll Down functionality
    Given the user launches the application
    When the user scrolls down to the footer and sees the Subscription section
    And the user clicks the scroll up arrow button
    Then the top hero heading should be visible on the home page

  @TC26
  Scenario: TC26 - Verify Scroll Up without Arrow button and Scroll Down functionality
    Given the user launches the application
    When the user scrolls down to the footer and sees the Subscription section
    And the user scrolls up to the top without clicking the arrow button
    Then the top hero heading should be visible on the home page