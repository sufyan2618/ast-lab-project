Feature: Discount codes, data-driven baskets and shipping thresholds
  As an online shopper
  I want discount codes and shipping rules to be applied consistently
  So that the price I see is always correct, no matter what is in my basket

  # Background (Task 2A): every scenario below starts from a guaranteed empty cart.
  Background:
    Given the cart is empty

  # ---------------------------------------------------------------------
  # Task 2B - Data Table step
  # ---------------------------------------------------------------------

  @regression
  Scenario: Adding a basket of items using a data table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 3        |
      | Notebook | 2        |
      | Backpack | 1        |
    Then the subtotal should be $56.00

  # ---------------------------------------------------------------------
  # Task 2A + 2B + 2C combined - Scenario Outline whose Data Table cells are
  # driven by the Examples table, covering discount codes (SAVE10, SAVE20 at
  # $99 and at $100, an invalid code) and the $50 free-shipping boundary.
  # The {money} custom parameter type (Task 2C) parses every "$..." value below.
  # ---------------------------------------------------------------------

  @regression
  Scenario Outline: Discount codes and shipping thresholds across different baskets
    When the customer adds these items:
      | item     | quantity |
      | Backpack | <backpackQty> |
      | Notebook | <notebookQty> |
      | Pen      | <penQty>      |
    And the customer applies the code <code>
    Then the discounted subtotal should be <discountedSubtotal>
    And the shipping cost should be <shipping>
    And the total should be <total>

    Examples:
      | backpackQty | notebookQty | penQty | code   | discountedSubtotal | shipping | total  |
      | 1           | 2           | 0      | SAVE10 | $45.00              | $5.00    | $50.00 |
      | 2           | 4           | 0      | SAVE20 | $80.00              | $0.00    | $80.00 |
      | 2           | 3           | 2      | SAVE20 | $99.00              | $0.00    | $99.00 |
      | 0           | 10          | 0      | SAVE10 | $45.00              | $5.00    | $50.00 |
      | 0           | 9           | 2      | SAVE10 | $44.10              | $5.00    | $49.10 |
      | 1           | 0           | 5      | SAVE10 | $45.00              | $5.00    | $50.00 |

  # ---------------------------------------------------------------------
  # Task 2C - Custom Parameter Type used on its own (the {code} type) plus
  # the {money} type, each used in more than one step across this file.
  # ---------------------------------------------------------------------

  @smoke
  Scenario: SAVE10 applies a flat 10% discount to any subtotal
    When the customer adds 1 x "Headphones" to the cart
    And the customer applies the code SAVE10
    Then the applied discount code should be SAVE10
    And the discounted subtotal should be $54.00

  @regression
  Scenario: SAVE20 gives no discount below the $100 threshold
    When the customer adds 1 x "Headphones" to the cart
    And the customer applies the code SAVE20
    Then the applied discount code should be SAVE20
    And the discounted subtotal should be $60.00

  @regression
  Scenario: SAVE20 gives 20% off once the subtotal reaches $100
    When the customer adds 1 x "Backpack" to the cart
    And the customer adds 1 x "Headphones" to the cart
    And the customer applies the code SAVE20
    Then the discounted subtotal should be $80.00
    And the total should be $80.00

  # ---------------------------------------------------------------------
  # Task 2G - shared World + exact error message for the third error rule
  # (the other two error rules are covered in cart.feature's negative scenarios)
  # ---------------------------------------------------------------------

  @negative
  Scenario: An unrecognised discount code is rejected
    When the customer adds 1 x "Notebook" to the cart
    And the customer attempts to apply the code "WELCOME5"
    Then an error "Invalid code" should be raised
    And the subtotal should be $5.00
