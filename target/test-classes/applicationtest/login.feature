
Feature: Login Functionality

	Scenario: Login with valid credentials
	Given user is on login page
	When user enters valid username "standard_user"
	And user enters valid password "secret_sauce"
	And user clicks on login Button 
	Then user should be navigated to Products page

	Scenario: Login with invalid credentials
	Given user is on login page
	When user enters invalid username "Test"
	And user enters invalid password "Test@1234"
	And user clicks on login Button
	Then user should see the error message
	
	Scenario: Login with invalid credentials
	Given user is on login page
	When user enters valid username "standard_user"
	And user clicks on login Button
	Then user should see the error message