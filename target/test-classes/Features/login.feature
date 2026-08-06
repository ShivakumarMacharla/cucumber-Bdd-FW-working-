Feature: Login page Automation of saucedemo App 



Scenario: Check login is successful with valid creden 
	Given User is on login page 
	When user enter valid username and password 
	And click on Login button 
	Then user is navigated to home page 
	And close the browser



#
#Scenario Outline: Check login is successful with datadrivern valid creden 
#	Given User is on login page 
#	When user enter valid "<username>" and "<password>" 
#	And click on Login button 
#	Then user is navigated to home page 
#	And close the browser
#	
#	Examples:
#	|username | password|
#	|standard_user|secret_sauce|
#	|error_user|secret_sauce|