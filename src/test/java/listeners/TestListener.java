package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

		    @Override
		    public void onStart(
		            ITestContext context) {

		        System.out.println(
		                "===== SUITE STARTED =====");
		    }

		    @Override
		    public void onTestStart(
		            ITestResult result) {

		        System.out.println(
		                "STARTED : "
		                        + result.getName());
		    }

		    @Override
		    public void onTestSuccess(
		            ITestResult result) {

		        System.out.println(
		                "PASSED : "
		                        + result.getName());
		    }
		    
		    @Override
		    public void onTestFailure(
		            ITestResult result) {

		        ScreenshotUtil.captureScreenshot(
		                result.getName());
		        System.out.println(
		                "FAILED : "
		                        + result.getName());

		        System.out.println(
		                result.getThrowable());
		    }


		    @Override
		    public void onTestSkipped(
		            ITestResult result) {

		        System.out.println(
		                "SKIPPED : "
		                        + result.getName());
		    }

		    @Override
		    public void onFinish(
		            ITestContext context) {

		        System.out.println(
		                "===== SUITE FINISHED =====");
		    }
		}