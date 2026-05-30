package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

public class FacebookRunner {
	@CucumberOptions(

	        features =
	                "src/test/resources/features/facebook.feature",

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
