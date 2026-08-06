package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	

	
	

	private By addToCart = By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']");
	

	
	//action methods
	public void clickOnAddToCartButton() {
		driver.findElement(addToCart).click();
		System.out.println("clickOnAddToCartButton");
	}
	public void clickONCartIcon() {
		
	}
	
	public void countRemoveButton() {
		
	}
	
}
