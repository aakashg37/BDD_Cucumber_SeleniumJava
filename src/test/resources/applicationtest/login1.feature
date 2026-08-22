Feature: SauceDemo Login Validation

Scenario Outline: Login with different credentials
	Given user is on SauceDemo login page
	When user enters username "<Username>" in the username field
	And user enters password "<Password>" in the password field
	And user clicks on login button of SauceDemo App
	Then user should see "<ExpectedResult>"
	
	Examples:
	|Username 					|Password 		|ExpectedResult |
	|standard_user				|secret_sauce	|Products	    |
	|problem_user				|secret_sauce	|Products	    |
	|performance_glitch_user		|secret_sauce	|Products	    |
