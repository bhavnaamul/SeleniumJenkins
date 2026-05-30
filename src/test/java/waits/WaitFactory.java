package waits;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverFactory;
import exception.WaitTimeoutException;

public class WaitFactory {
	private static final int DEFAULT_TIMEOUT = 10;

	public static WebElement waitForElementVisible(By locator) {

		try {

			WebDriverWait wait = new WebDriverWait(

					DriverFactory.getDriver(),

					Duration.ofSeconds(DEFAULT_TIMEOUT));

			return wait.until(

					ExpectedConditions.visibilityOfElementLocated(locator));

		}

		catch (Exception e) {

			throw new WaitTimeoutException(

					"Element not visible within timeout : " + locator);
		}
	}

	public static WebElement waitForElementClickable(By locator) {

		try {

			WebDriverWait wait = new WebDriverWait(

					DriverFactory.getDriver(),

					Duration.ofSeconds(DEFAULT_TIMEOUT));

			return wait.until(

					ExpectedConditions.elementToBeClickable(locator));

		}

		catch (Exception e) {

			throw new WaitTimeoutException(

					"Element not clickable : " + locator);
		}
	}

	public static WebElement fluentWait(By locator) {

		try {

			Wait<WebDriver> wait =

					new FluentWait<>(DriverFactory.getDriver())

							.withTimeout(Duration.ofSeconds(20))

							.pollingEvery(Duration.ofSeconds(2))

							.ignoring(NoSuchElementException.class)

							.ignoring(StaleElementReferenceException.class);

			return wait.until(

					driver -> driver.findElement(locator));

		}

		catch (Exception e) {

			throw new WaitTimeoutException(

					"Fluent wait failed : " + locator);
		}
	}
	
	public static void waitForPageLoad() {

	    try {

	        WebDriverWait wait =

	                new WebDriverWait(

	                        DriverFactory.getDriver(),

	                        Duration.ofSeconds(20));

	        wait.until(

	                CustomExpectedConditions
	                        .pageLoadCompleted());
	    }

	    catch (Exception e) {

	        throw new WaitTimeoutException(

	                "Page load timeout");
	    }
	}
	
	public static void waitForLoaderToDisappear(
	        By loader) {

	    WebDriverWait wait =

	            new WebDriverWait(

	                    DriverFactory.getDriver(),

	                    Duration.ofSeconds(20));

	    wait.until(

	            ExpectedConditions
	                    .invisibilityOfElementLocated(
	                            loader));
	}
}
