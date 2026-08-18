
Feature: Login Functionality

	Scenario: Login with valid credentials
	Given user is on login page
	When user enters valid username "standard_user"
	And user enters valid password "secret_sauce"
	And user clicks on login Button 
	Then user should be navigated to Products page
