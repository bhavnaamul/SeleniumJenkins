package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	//ThreadLocal provides isolated WebDriver instances for each execution thread, preventing session overwriting and enabling stable parallel execution.
	// private static WebDriver driver;

//	public static void initializeDriver() {
//
//		String browser = ConfigManager.getProperty("browser");
//
//		if (browser.equalsIgnoreCase("chrome")) {
//
//			WebDriverManager.chromedriver().setup();
//
//			driver = new ChromeDriver();
//
//			driver.manage().window().maximize();
//		}
//	}
//
//	public static WebDriver getDriver() {
//
//		return driver;
//	}
//
//	public static void quitDriver() {
//		if (driver != null) {
//
//			driver.quit();
//		}
//	}

	// Thread-safe driver storage

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	// Initialize Driver

	public static void initializeDriver() {


        String browser =
                System.getProperty(
                        "browser",
                        ConfigManager.getProperty("browser"));

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();

            driver.set(new ChromeDriver());
        }

        else if (browser.equalsIgnoreCase("firefox")) {

            WebDriverManager.firefoxdriver().setup();

            driver.set(new FirefoxDriver());
        }
	}

	// Get Driver

	public static WebDriver getDriver() {

		return driver.get();

	}
	// Quit Driver

	public static void quitDriver() {

		if (getDriver() != null) {

			getDriver().quit();

			driver.remove();
		}
	}
}
