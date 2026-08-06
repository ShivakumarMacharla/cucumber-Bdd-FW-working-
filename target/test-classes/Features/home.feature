Feature: Validate the add to cart functionality 

Scenario: Add the items to the card 
	Given User is on login page 
	When user enter valid username and password 
	And click on Login button 
	Then user is navigated to home page 
	Then user able to add the items to cart 
	Then validate the items are added or not 
	And close the browser