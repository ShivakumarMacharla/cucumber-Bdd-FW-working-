package stepDefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPage;

public class Loginstep extends BaseClass{

  //  WebDriver driver;
	LoginPage loginpage;
	public static final Logger log = LogManager.getLogger(Loginstep.class);

	
	@Given("User is on login page")
	public void user_is_on_login_page() {
		launchBrowser();

		driver.get("https://www.saucedemo.com/");
		loginpage = new LoginPage(driver);
		log.info("user_is_on_login_page");
	}

	@When("user enter valid username and password")
	public void user_enter_valid_username_and_password() {
		loginpage = new LoginPage(driver);
		loginpage.enterUsername();
		loginpage.enterPassword();
	}

	@When("click on Login button")
	public void click_on_login_button() {
		loginpage = new LoginPage(driver);
		loginpage.clickOnLogin();
		log.info("click_on_login_button");
	}

	@Then("user is navigated to home page")
	public void user_is_navigated_to_home_page() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "Swag Labs");
		log.info("user_is_navigated_to_home_page");
	}

	@Then("close the browser")
	public void close_the_browser() {
		driver.close();
		log.info("close_the_browser");
	}
	@When("user enter valid {string} and {string}")
	public void user_enter_valid_and(String username, String password) {
		loginpage = new LoginPage(driver);
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		log.info("user_enter_valid_and");
	}



}
