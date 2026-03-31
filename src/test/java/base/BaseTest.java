package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import driverFactory.DriverFactory;

public class BaseTest {
	protected WebDriver driver;
	
	@BeforeClass
	public void setUpTest() {
		String bw = System.getProperty("browser");
		DriverFactory.initDriver(bw);
		driver = DriverFactory.getDriver();
		driver.get("https://google.com");
	}
	
	@AfterClass
	public void tearDown() {
		DriverFactory.killDriver();
	}

}
