
@tag
Feature: Purchase the order from Ecommerce website
  I want to use this template for my feature file
  
  Background:
  Given I landed on Ecommerce page

  @Regression
  Scenario Outline: Positive test of submitting the order
    Given Logged in with email <email> and password <password>
    When I add product <productName> to Cart
    And Checkout <productName> and submit the order
    Then "THANK YOU FOR THE ORDER." message is displayed on ConfirmaionPage

    Examples: 
      | email                  | password        | productName     |
      | vbspurnanath@gmail.com | Voonna09        | ADIDAS ORIGINAL |
     
