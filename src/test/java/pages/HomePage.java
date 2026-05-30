package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import config.ConfigManager;
import driver.DriverFactory;
import utils.ElementActions;

public class HomePage {

//	WebDriver driver = DriverFactory.getDriver();
//
//	public void launchApplication() {
//
//		driver.get(ConfigManager.getProperty("base.url"));
//	}
//
//	public String getPageTitle() {
//
//		return driver.getTitle();
//	}
	
	
	   By textField =   By.id("user-name");
	   By searchBtn = By.id("user-name");
    WebDriver driver;

    public HomePage() {

        driver = DriverFactory.getDriver();
    }

    public void launchApplication() {

        driver.get(
                ConfigManager
                        .getProperty("base.url"));
    }

    public String getPageTitle() {

        return driver.getTitle();
    }
    
    public void searchtextInGoogele(String text) {
		
		ElementActions.type( textField,  text);
		
		ElementActions.click( searchBtn);
	}
    
}