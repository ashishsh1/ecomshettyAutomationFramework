
@tag
Feature: Purchase the order from Ecommerce Website
	I want to use this template for my feature file

	Background:
	Given I landed on Ecommerce Page


	#@tag2
	@Regression
	Scenario Outline: Positive Test of submitting the order
	Given Logged in with username <email> and password <password>
    When I add  product <productName> to cart
    And Checkout <productName> and submit the order
	Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage  
	
	Examples:   
      | email    				 | password 	| productName |
      | smartysam1995@gmail.com  | Password@00  | ZARA COAT 3 |
     # | akikokaitaro@gmail.com   | Password@00	|
