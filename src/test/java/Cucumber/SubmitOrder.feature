Feature:
Purchase the order from ecommerce website

Background:
Given I landed on Ecommerce Page

  Scenario Outline:
Positive test of submitting the order

Given Login with "<username>" and "<password>"
When I add "<productname>" to cart
And Checkout "<productname>" and submit the order
Then verify message is displayed on ConfirmationPage

Examples:
| username              | password | productname |
|thakurnipun9@gmail.com | Nipun@123| ZARA COAT 3 |
