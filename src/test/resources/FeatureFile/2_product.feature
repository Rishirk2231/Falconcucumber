Feature: Added products and go to checkout page

Scenario: Verify add products and redirect to checkout page

Given user added four products
When user redirects to cart page
Then user takes the product list in text
Then user clicks checkout button
Then user clicks make payment button