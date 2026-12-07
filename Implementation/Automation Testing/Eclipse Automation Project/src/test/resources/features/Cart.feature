Feature: Shopping Cart

  Scenario: TC12 - Add products in cart
    Given the user opens the products page
    When the user adds product 1 and continues shopping
    And the user adds product 2 and views the cart
    Then the cart should contain 2 products
    
  Scenario: TC13 - Verify product quantity in cart
    Given the user opens the home page
    Then the home page should be visible
    When the user clicks view product 1
    Then the product details page should be visible
    When the user sets the quantity to 4
    And the user clicks add to cart on the product details page
    And the user clicks view cart
    Then the product quantity in the cart should be 4
    
  Scenario: TC17 - Remove products from cart
    Given the user opens the products page
    When the user adds product 1 and continues shopping
    And the user adds product 2 and views the cart
    Then the cart should contain 2 products
    When the user removes product 1 from the cart
    Then product 1 should be removed from the cart
    
  Scenario: TC11 - Verify subscription in cart page
    Given the user opens the home page
    Then the home page should be visible
    When the user clicks the cart button in the header
    Then the cart page should be visible
    When the user scrolls down to the footer of the cart page
    Then the cart page subscription text should be visible
    When the user subscribes from the cart page with email "test.cart@example.com"
    Then the cart page subscription success message should be visible
    
  Scenario: TC22 - Add to cart from recommended items
    Given the user opens the home page
    Then the home page should be visible
    When the user scrolls down to the bottom of the home page
    Then the recommended items section should be visible
    When the user adds a product from the recommended items to the cart
    And the user clicks view cart
    Then the recommended product should be displayed in the cart page
    
  Scenario: TC20 - Search products and verify cart after login
    Given the user opens the home page
    Then the home page should be visible
    When the user clicks the products button in the header
    Then the all products page should be visible
    When the user searches for the product "Top"
    Then the searched products title should be visible
    And the searched products should be visible
    When the user adds all searched products to the cart
    And the user clicks the cart button in the header
    Then the cart page should be visible
    And the searched products should be displayed in the cart
    When the user clicks the signup login button
    And the user logs in with email "teamdepi2@gmail.com" and password "1234567"
    Then the user should be logged in
    When the user clicks the cart button in the header
    Then the cart page should be visible
    And the searched products should be displayed in the cart