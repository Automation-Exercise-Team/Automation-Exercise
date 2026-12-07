Feature: Products Tests

  @TC08
  Scenario: Verify All Products and product detail page
    Given the user opens the home page
    Then the home page should be visible
    When the user navigates to the products page for TC08
    Then the all products page should be visible for TC08
    And the products list should be visible
    When the user views the first product
    Then the first product details should be visible

  @TC09
  Scenario: Search Product
    Given the user opens the home page
    Then the home page should be visible
    When the user clicks Products for TC09
    Then the All Products page should be visible for TC09
    When the user searches for product "Blue Top" for TC09
    Then the Searched Products title should be visible for TC09
    And the related search results should be visible for TC09

  @TC18
  Scenario: View Category Products
    Given the user opens the home page
    Then the home page should be visible
    Then the categories sidebar should be visible for TC18
    When the user clicks Women category for TC18
    And the user clicks Dress subcategory for TC18
    Then the Women Dress category page should be visible
    When the user clicks Men category for TC18
    And the user clicks Jeans subcategory for TC18
    Then the Men Jeans category page should be visible

  @TC19
  Scenario: View & Cart Brand Products
    Given the user opens the home page
    Then the home page should be visible
    When the user clicks the products button in the header
    Then the all products page should be visible
    Then the brands list should be visible for TC19
    When the user clicks brand "Polo" for TC19
    Then the "Polo" brand products page should be visible for TC19
    When the user clicks brand "H&M" for TC19
    Then the "H&M" brand products page should be visible for TC19

  @TC21
  Scenario: Add review on product
    Given the user opens the home page
    Then the home page should be visible
    When the user clicks Products for TC21
    Then the All Products page should be visible for TC21
    When the user views a product for TC21
    Then the Write Your Review section should be visible
    When the user enters review details
    And the user submits the review
    Then the review success message should be visible
