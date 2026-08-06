package stepDefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.HomePage;
import pageObjects.LoginPage;

public class Homestep extends BaseClass {
	
	
	HomePage homepage;
	public static final Logger log = LogManager.getLogger(Homestep.class);  // print the logs with specific current classname
	
	
	
	@Then("user able to add the items to cart")
	public void user_able_to_add_the_items_to_cart() {
		homepage = new HomePage(driver);
		homepage.clickOnAddToCartButton();
		log.info("user_able_to_add_the_items_to_cart");
		
		
	}

	@Then("validate the items are added or not")
	public void validate_the_items_are_added_or_not() {
		System.out.println("validate_the_items_are_added_or_not");
		
		log.info("validate_the_items_are_added_or_not");
	}

}
