package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

public class BrowserStackRunner {
	@CucumberOptions(

	        features =
	                "src/test/resources/features/Browserstack.feature",

	        glue = {
	                "stepdefinitions",
	                "hook"
	        },

	        plugin = {
	                "pretty"
	        }

	)

	public class CheckoutRunner
	        extends AbstractTestNGCucumberTests {
}
}
