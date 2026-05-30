package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import exception.ElementNotFoundException;
import waits.WaitFactory;

public class ElementActions {

	public static void click(By locator) {

		try {

			WebElement element =

					WaitFactory.waitForElementClickable(locator);

			element.click();
		}

		catch (Exception e) {

			throw new ElementNotFoundException(

					"Unable to click element : " + locator);
		}
	}

	public static void type(By locator, String text) {

		try {

			WebElement element =

					WaitFactory.waitForElementVisible(locator);

			element.clear();

			element.sendKeys(text);
		}

		catch (Exception e) {

			throw new ElementNotFoundException(

					"Unable to type in element : " + locator);
		}
	}
}