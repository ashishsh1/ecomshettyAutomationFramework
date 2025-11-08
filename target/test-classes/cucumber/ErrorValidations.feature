
@tag
Feature: Error Validation
	I want to use this template for my feature file


	#@tag2
	@ErrorValidation
	Scenario Outline: Negative Test of login
	Given I landed on Ecommerce Page
	When Logged in with username <email> and password <password>
	Then "Incorrect email or password." message is displayed 
	
	Examples:   
      | email    				 | password 	| 
      | smartysam1995@gmail.com  | Password@00klk  |
