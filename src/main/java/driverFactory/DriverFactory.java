package driverFactory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void initDriver(String browser) {
		
		System.out.println(browser);
		
		if(browser.equals(null)) {
			throw new RuntimeException("Browser parameter fails");
		}

		ChromeOptions opt = new ChromeOptions();
//		 --start-maximized
		opt.addArguments("--start-maximized");

		if (browser.equals("chrome")) {
			driver.set(new ChromeDriver(opt));
		} else if (browser.equals("edge"))  {
			EdgeOptions op = new EdgeOptions();
			op.addArguments("--start-maximized");
			driver.set(new EdgeDriver());
			System.out.println("edge selected");
		} else {
			driver.set(new ChromeDriver(opt));
		}
	}

	public static void killDriver() {
		if(driver != null) {
			try {
				Thread.sleep(Duration.ofSeconds(5));
				driver.get().quit();
				driver.remove();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
