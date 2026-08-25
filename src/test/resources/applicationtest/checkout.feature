Feature: Checkout Funtionality

Scenario:	Complete checkout with user information

	Given user is logged in SauceDemo application
	When user adds "Sauce Labs Backpack" into cart
	And user proceeds to the checkout 
	When user enters customer information 
	|FirstName  |LastName |PostalCode|
	|Virat      |Kohli    |411001    |
	And clicks on the continue Button 
	Then user should navigate to Checkout overview page 