Feature: Amazon Shopping
  Scenario: Login, add product, and check cart
    Given I am on the Amazon login page
    When I login with valid credentials
    And I search for "Echo Dot"
    And I add the product to the cart
    Then I should see "Echo Dot" in the cart
