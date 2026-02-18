Feature:    Verify Login Functionality
@Negative
Scenario Outline: Verify the Login fetaure with invalid credential
Given User is on Login Page
When User enter the "<Username>" and "<Password>" 
And Click on the Login button
Then Error message should be display

Examples:
|Username|Password|
|Admin1|admin1232|
|Admin11|admin12322|

@Positive
Scenario:Verify the login feature with valid credential
Given User is on Login Page
When User enter the "Admin" and "admin123"
And Click on the Login button
Then  User should be navigated to Dashboard page





