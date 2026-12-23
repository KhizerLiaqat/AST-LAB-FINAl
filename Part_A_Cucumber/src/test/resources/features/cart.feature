Feature: Shopping cart
  Customers can manage their shopping cart and see accurate prices and shipping.

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item
    When the customer adds 1 "Pen"
    Then the cart contains 1 "Pen"
    And the subtotal is 2.00 dollars

  @smoke
  Scenario: Add the same item twice
    When the customer adds 2 "Notebook"
    And the customer adds 3 "Notebook"
    Then the cart contains 5 "Notebook"
    And the subtotal is 25.00 dollars

  @regression
  Scenario: Remove an item
    When the customer adds 1 "Backpack"
    And the customer adds 2 "Pen"
    And the customer removes "Backpack"
    Then the cart contains 2 "Pen"
    But the cart does not contain "Backpack"
    And the subtotal is 4.00 dollars

  @smoke
  Scenario: Empty cart total
    Then the total is $0.00

  @regression
  Scenario: Calculate mixed item subtotal
    When the customer adds 1 "Backpack"
    And the customer adds 2 "Notebook"
    Then the subtotal is 50.00 dollars
    And the cart contains 2 "Notebook"

  @regression
  Scenario: Charge shipping below 50 dollars
    When the customer adds 1 "Backpack"
    Then the shipping is $5.00
    And the total is $45.00

  @smoke
  Scenario: Free shipping from 50 dollars
    When the customer adds 1 "Headphones"
    Then the shipping is $0.00
    And the total is $60.00

  @negative @regression
  Scenario: Reject zero quantity
    When the customer adds 0 "Pen"
    Then the error is "Quantity must be at least 1"
    And the cart does not contain "Pen"

  @negative @regression
  Scenario: Reject the eleventh unit
    When the customer adds 10 "Pen"
    And the customer adds 1 "Pen"
    Then the error is "Maximum 10 units per item"
    And the cart contains 10 "Pen"

  @negative @regression
  Scenario: Removed item is absent
    When the customer adds 1 "Notebook"
    And the customer removes "Notebook"
    Then the cart does not contain "Notebook"
    And the total is $0.00
