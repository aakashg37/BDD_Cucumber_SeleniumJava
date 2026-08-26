Feature: SauceDemo Produt Functionality

Background: 
	Given user is logged into SauceDemo app
	And user is on product page
	
Scenario Outline: Add different products to cart
	When user adds "<Product>" into the cart of SauceDemo App
	Then cart should display "<Product>"
	
Examples:
|Product  |
|Sauce Labs Backpack  	 |
|Sauce Labs Bike Light 	 |	
|Sauce Labs Bolt T-Shirt  |