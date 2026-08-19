Feature: Products Webpage Functionality

Scenario: Add a product to cart
	Given user is logged into SauceDemo Application
	And user is on the Products page
	When user adds "add-to-cart-sauce-labs-backpack" to the cart
	Then cart should contain 1 item
	