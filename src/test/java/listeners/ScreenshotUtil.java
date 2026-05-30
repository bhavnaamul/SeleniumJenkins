package listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import driver.DriverFactory;

public class ScreenshotUtil {
	  public static String captureScreenshot(
	            String testName) {

	        File source =

	                ((TakesScreenshot)
	                        DriverFactory.getDriver())

	                        .getScreenshotAs(
	                                OutputType.FILE);

	        String path =

	                "screenshots/"
	                        + testName
	                        + ".png";

	        try {

	            FileUtils.copyFile(
	                    source,
	                    new File(path));
	        }

	        catch (IOException e) {

	            e.printStackTrace();
	        }

	        return path;
	    }
	}