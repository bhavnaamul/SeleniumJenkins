package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

public class GoogleRunner {
	@CucumberOptions(

	        features =
	                "src/test/resources/features/google.feature",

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

