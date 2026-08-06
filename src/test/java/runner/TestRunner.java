package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
//		tags= "@smoke and @regression or @sanity",
		features= {"src/test/resources/Features/home.feature"},
		glue= {"stepDefinitions"},
		plugin= {"pretty","html:target/cucuber-reports.html"}
		
		)


public class TestRunner extends AbstractTestNGCucumberTests {

}
