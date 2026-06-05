Feature: Payment Management

  Scenario: Create a valid payment
    Given the user provides valid payment details
    When the payment is submitted
    Then the payment should be created with status "INITIATED"

  Scenario: Reject payment with invalid amount
    Given the user provides payment details with amount -100
    When the payment is submitted
    Then the payment creation should fail with bad request