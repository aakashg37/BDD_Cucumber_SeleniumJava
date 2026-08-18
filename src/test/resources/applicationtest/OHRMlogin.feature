Feature: Login Functionality
	
	Scenario: Login with valid credential
	Given user is on login page of orangeHrm
	When user enter valid username "Admin"
	And user enter valid password "admin123"
	And User clicks on login Button
	Then User Should be navigated to Dashboard Page