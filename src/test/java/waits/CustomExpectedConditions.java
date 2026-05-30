package waits;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class CustomExpectedConditions {
	  public static ExpectedCondition<Boolean>
	    pageLoadCompleted() {

	        return driver ->

	                ((JavascriptExecutor) driver)

	                        .executeScript(

	                                "return document.readyState")

	                        .equals("complete");
	    }
	}