Feature: Payment functionality using card

Scenario: Verify payment using card functionality

Given User in payment page
Then User enter payment details
|owner|cardnumber|Month|Year|CVV|
|Rishi|4242424242424242|August|2026|159|
Then User clicks paynow button