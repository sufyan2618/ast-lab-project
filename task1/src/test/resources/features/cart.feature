Feature: Shopping Cart
  As an online shopper
  I want to add and remove items from my cart and see an accurate total
  So that I always know exactly what I will be charged before I pay

  # ---------------------------------------------------------------------
  # Task 1B - basic behaviours (6 required scenarios)
  # ---------------------------------------------------------------------

  @smoke
  Scenario: Add one item to the cart
    Given the cart is empty
    When the customer adds 1 x "Pen" to the cart
    Then the cart should contain 1 x "Pen"
    And the subtotal should be $2.00

  @regression
  Scenario: Adding the same item twice increases its quantity
    Given the cart is empty
    When the customer adds 2 x "Notebook" to the cart
    And the customer adds 3 x "Notebook" to the cart
    Then the cart should contain 5 x "Notebook"
    And the subtotal should be $25.00

  @regression
  Scenario: Removing an item takes it out of the cart
    Given the cart is empty
    When the customer adds 1 x "Backpack" to the cart
    And the customer adds 2 x "Pen" to the cart
    But the customer removes "Backpack" from the cart
    Then the cart should not contain "Backpack"
    And the subtotal should be $4.00

  @smoke
  Scenario: An empty cart has a total of $0
    Given the cart is empty
    Then the subtotal should be $0.00
    And the total should be $0.00

  @regression
  Scenario: Subtotal of a mixed basket of items
    Given the cart is empty
    When the customer adds 2 x "Pen" to the cart
    And the customer adds 1 x "Notebook" to the cart
    And the customer adds 1 x "Headphones" to the cart
    Then the subtotal should be $69.00

  @regression
  Scenario: Shipping is charged when the discounted subtotal is below $50
    Given the cart is empty
    When the customer adds 1 x "Notebook" to the cart
    Then the shipping cost should be $5.00
    And the total should be $10.00

  @smoke
  Scenario: Shipping is free once the discounted subtotal reaches $50
    Given the cart is empty
    When the customer adds 10 x "Notebook" to the cart
    Then the subtotal should be $50.00
    And the shipping cost should be $0.00
    And the total should be $50.00

  # ---------------------------------------------------------------------
  # Task 1E - negative scenarios (3 required): something refused or absent
  # ---------------------------------------------------------------------

  @negative
  Scenario: A quantity of zero is refused
    Given the cart is empty
    When the customer attempts to add 0 x "Pen" to the cart
    Then an error "Quantity must be at least 1" should be raised
    And the cart should not contain "Pen"

  @negative
  Scenario: Adding an eleventh unit of an item is refused
    Given the cart is empty
    When the customer adds 10 x "Headphones" to the cart
    And the customer attempts to add 1 x "Headphones" to the cart
    Then an error "Quantity cannot exceed 10" should be raised
    And the cart should contain 10 x "Headphones"

  @negative
  Scenario: A removed item must not appear in the cart afterwards
    Given the cart is empty
    When the customer adds 4 x "Backpack" to the cart
    And the customer removes "Backpack" from the cart
    Then the cart should not contain "Backpack"
    And the subtotal should be $0.00
