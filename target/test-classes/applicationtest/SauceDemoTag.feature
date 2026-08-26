Feature: SauceDemo App

@Akash @login @Smoke
Scenario: Verify valid login
Given user is on SauceDemoApp login page
When user enters valid username
And user enters valid password
And user clicks on Login button
Then user should be navigated to Product page

@Regression
Scenario: Verify Products page
Given user is logged in to SauceDemo
Then Products page should be displayed

@Sanity
Scenario: Verify product is displayed
Given user is logged in to SauceDemo
Then Sauce Labs Backpack should be displayed

@Cart @Smoke
Scenario: Add product to cart
Given user is logged in to SauceDemo
When user adds Sauce Labs Backpack to the cart
Then cart should display one product

@Akash @Checkout @E2E @Regression
Scenario: Complete checkout
Given user is logged in to SauceDemo
When user adds Sauce Labs Backpack to the cart
And user proceeds to checkout of SauceDemo App
And user enters customer information into form
And user clicks on Continue button
And user clicks on Finish button
Then order confirmation message should be displayed

@Sanity
Scenario: Verify invalid login
Given user is on SauceDemoApp login page
When user enters invalid username
And user enters invalid password
And user clicks on Login button
Then login error message should be displayed
