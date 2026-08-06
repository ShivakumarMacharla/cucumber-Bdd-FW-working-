Feature: Validating hamberg menu options
Scenario: Mousehovering the hamberg options
Given User is on login page 
	When user enter valid username and password 
	And click on Login button 
	Then user is navigated to home page 
	When user click on hamberg menu
	 And user mouse hover all the options
	 And user click on About option in hamberg
	 Then user navigate to about page
	 When user select sauce AI for Insights option in Products 