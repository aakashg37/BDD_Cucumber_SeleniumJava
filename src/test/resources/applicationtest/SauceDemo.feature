Feature: SauceDemo Application
 
Scenario: Verify Product page is displayed
	Given user is logged into SauceDemo App
	Then user should be on Products page
	
Scenario: Add Product to Cart
	Given user is logged into SauceDemo App
	When user adds "Sauce Labs Backpack" to the cart of SauceDemo App
	Then Cart should display "1" item

Scenario: Remove Product from Cart
	Given user is logged into SauceDemo App
	When user adds "Sauce Labs Backpack" to the cart of SauceDemo App
	And user opens the cart page
	When user remove "Sauce Labs Backpack" from the cart
	Then cart should be empty
	