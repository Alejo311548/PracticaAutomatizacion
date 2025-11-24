#Author:  Junior Moreno
  #language:  en

Feature: Product Selection and Configuration

  Background:
    Given I am on the Automation Exercise home page.
  Scenario: Adding a product with specific options to the cart
    Given that the user logs in with valid credentials
    And the user is authenticated and on the productpage
    When the user searches for a product named Blue Top
    And selects the product named "Blue Top" from the search results list
    And the user presses the "Add to Cart" button
    And the user presses the "View Cart" button
    Then the mini-cart should show product named Blue Top item

      # Checkout steps
      When the user presses the Proceed To Checkout button
      And the user presses the Place Order button
      And the user fills the payment information with:
        | name_on_card     | Alejandro      |
        | card_number      | 123412341234   |
        | cvc              | 123            |
        | expiration_month | 12             |
        | expiration_year  | 2028           |
      And the user presses the Pay and Confirm Order button
      And the user presses the Download Invoice button
      Then the user should complete the purchase and download the invoice successfully
