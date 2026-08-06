package stepDefinitions;



import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

    protected static WebDriver driver;
    public static final Logger log = LogManager.getLogger(BaseClass.class);
    public void launchBrowser() {

        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            log.info("launched Browser");
        }
    }

    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
            driver = null;
            log.info("Closed Browser");
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}