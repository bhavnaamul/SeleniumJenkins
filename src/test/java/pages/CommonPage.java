package pages;

import org.openqa.selenium.WebDriver;

import config.ConfigManager;
import driver.DriverFactory;

public class CommonPage {

    WebDriver driver;

    public CommonPage() {

        driver = DriverFactory.getDriver();
    }

    public void launchApplication() {

        driver.get(
                ConfigManager.getProperty(
                        "base.url"));
    }

    public String getTitle() {
        return driver.getTitle();
    }
}