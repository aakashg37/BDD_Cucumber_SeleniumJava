Feature: Products Webpage Functionality

Background:
	Given user is logged into SauceDemo Application
	And user is on the Products page

Scenario: Add a product to cart
	When user adds "Sauce Labs Backpack" to the cart
	Then cart should contain "1" item

Scenario: Add Multiple products to the cart 
	When user adds "Sauce Labs Bike Light" to the cart
	And user adds "Sauce Labs Bolt T-Shirt" to the cart
	Then cart should contain "2" item