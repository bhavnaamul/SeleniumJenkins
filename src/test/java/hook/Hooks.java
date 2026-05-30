package hook;

import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
//	@Before
//
//	public void setup() {
//
//		DriverFactory.initializeDriver();
//	}
//
//	@After
//
//	public void teardown() {
//
//		DriverFactory.quitDriver();
//	}

	@Before

	public void setup() {

		DriverFactory.initializeDriver();

		System.out.println("Driver Initialized For Thread : " + Thread.currentThread().getId());
	}

	@After

	public void teardown() {

		DriverFactory.quitDriver();

		System.out.println("Driver Closed For Thread : " + Thread.currentThread().getId());
	}

}
