package StepDefinition;

import JavaUtils.TestContext;
import POModel.LoginPOM;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPage {
	TestContext testcontext;
	LoginPOM loginpage;

	public LoginPage(TestContext context) {
		this.testcontext = context;
	
	}

	@Given("User is on Login Page")
	public void user_is_on_login_page() {
		loginpage=testcontext.PageOM.verifyLogin();
		loginpage.getUrl();
		testcontext.wait.waitUtil();

	}

	@When("User enter the {string} and {string}")
	public void user_enter_the_credentials(String username, String password) {
	    loginpage.loginUserName(username);
	    loginpage.loginPassword(password);
	}


	

	@And("Click on the Login button")
	public void clickButton() {
		loginpage.loginClick();

	}

	@Then("Error message should be display")
	public void user_able_to_login_succefully() {
		

	}

@Then("User should be navigated to Dashboard page")
public void error_message_should_be_display() {
   
}

}
