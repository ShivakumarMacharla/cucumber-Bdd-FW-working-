package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	
	//locators
	private By usernameFiled = By.xpath("//input[@id='user-name']");
	private By passwordField = By.xpath("//input[@id='password']");
	private By loginButton = By.id("login-button");
	
	
	//action methods
	public void enterUsername(String username) {
		driver.findElement(usernameFiled).sendKeys(username);
	}
	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}
	public void clickOnLogin() {
		driver.findElement(loginButton).click();
	}
	public void enterUsername() {
		driver.findElement(usernameFiled).sendKeys("standard_user");
	}
	public void enterPassword() {
		driver.findElement(passwordField).sendKeys("secret_sauce");
	}
	
	
}
