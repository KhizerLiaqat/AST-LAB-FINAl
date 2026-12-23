Feature: Discount codes and shipping
  Customers receive eligible discounts and shipping based on the discounted subtotal.

  Background:
    Given an empty cart

  @regression
  Scenario Outline: Calculate the cost for different discount and shipping conditions
    When the customer adds these items
      | item    | quantity |
      | <item1> | <qty1>   |
      | <item2> | <qty2>   |
      | <item3> | <qty3>   |
    And the customer chooses discount option "<code>"
    Then the discount outcome is "<outcome>"
    And the subtotal is <subtotal> dollars
    And the discounted subtotal is <discounted>
    And the shipping is <shipping>
    And the total is <total>

    Examples: Eligible discounts and shipping thresholds
      | item1      | qty1 | item2    | qty2 | item3    | qty3 | code   | outcome  | subtotal | discounted | shipping | total  |
      | Pen        | 1    | Notebook | 1   | Pen      | 1    | SAVE10 | No error | 9.00     | $8.10      | $5.00    | $13.10 |
      | Pen        | 2    | Notebook | 5   | Notebook | 5    | SAVE10 | No error | 54.00    | $48.60     | $5.00    | $53.60 |
      | Pen        | 3    | Notebook | 5   | Notebook | 5    | SAVE10 | No error | 56.00    | $50.40     | $0.00    | $50.40 |
      | Headphones | 1    | Notebook | 6   | Pen      | 5    | SAVE20 | No error | 100.00   | $80.00     | $0.00    | $80.00 |
      | Backpack   | 1    | Notebook | 1   | Pen      | 2    | NONE   | No error | 49.00    | $49.00     | $5.00    | $54.00 |
      | Backpack   | 1    | Notebook | 1   | Notebook | 1    | NONE   | No error | 50.00    | $50.00     | $0.00    | $50.00 |

    @negative
    Examples: Refused discounts
      | item1      | qty1 | item2    | qty2 | item3 | qty3 | code   | outcome                                   | subtotal | discounted | shipping | total  |
      | Headphones | 1    | Notebook | 7    | Pen   | 2    | SAVE20 | SAVE20 requires subtotal of at least $100 | 99.00    | $99.00     | $0.00    | $99.00 |
      | Backpack   | 1    | Notebook | 1    | Pen   | 2    | BAD    | Invalid code                              | 49.00    | $49.00     | $5.00    | $54.00 |
