Feature: Checkout Automation

  @TC14
  Scenario: TC14 - Place Order Register while Checkout
    Given the checkout user opens the home page
    When the checkout user adds the first product to the cart
    And the checkout user opens the cart and proceeds to checkout
    And the checkout user chooses Register Login from the checkout popup
    And the checkout user fills the signup form and creates an account
    And the checkout user continues after account creation
    And the checkout user opens the cart and proceeds to checkout
    Then the checkout address details should be visible
    When the checkout user places the order with a comment
    And the checkout user enters valid test payment details and confirms
    Then the checkout order should be placed successfully
    When the checkout user deletes the account
    Then the checkout account should be deleted

  @TC15
  Scenario: TC15 - Place Order Register before Checkout
    Given the checkout user opens the home page
    When the checkout user registers a new account from the signup page
    And the checkout user continues after account creation
    And the checkout user adds the first product to the cart
    And the checkout user opens the cart and proceeds to checkout
    Then the checkout address details should be visible
    When the checkout user places the order with a comment
    And the checkout user enters valid test payment details and confirms
    Then the checkout order should be placed successfully
    When the checkout user deletes the account
    Then the checkout account should be deleted

  @TC16
  Scenario: TC16 - Place Order Login before Checkout
    Given the checkout user opens the home page
    When the checkout user logs in with the shared test account
    And the checkout user adds the first product to the cart
    And the checkout user opens the cart and proceeds to checkout
    Then the checkout address details should be visible
    When the checkout user places the order with a comment
    And the checkout user enters valid test payment details and confirms
    Then the checkout order should be placed successfully

  @TC23
  Scenario: TC23 - Verify Address Details in Checkout Page
    Given the checkout user opens the home page
    When the checkout user registers a new account from the signup page
    And the checkout user continues after account creation
    And the checkout user adds the first product to the cart
    And the checkout user opens the cart and proceeds to checkout
    Then the checkout address details should be visible
    And the checkout address details should match the registration details
    When the checkout user deletes the account
    Then the checkout account should be deleted

  @TC24
  Scenario: TC24 - Download Invoice after Purchase Order
    Given the checkout user opens the home page
    When the checkout user registers a new account from the signup page
    And the checkout user continues after account creation
    And the checkout user adds the first product to the cart
    And the checkout user opens the cart and proceeds to checkout
    Then the checkout address details should be visible
    When the checkout user places the order with a comment
    And the checkout user enters valid test payment details and confirms
    Then the checkout order should be placed successfully
    When the checkout user downloads the invoice
    Then the checkout invoice should be downloaded
    When the checkout user deletes the account
    Then the checkout account should be deleted