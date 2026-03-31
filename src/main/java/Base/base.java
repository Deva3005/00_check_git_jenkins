package Base;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class base {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public base(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public WebElement isElementVisible(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}
	
    public void clickElement(WebElement element) {
    	isElementVisible(element).click();
    }
    
    public void sendTexttoElement(WebElement element,String message) {
    	isElementVisible(element).sendKeys(message);
    }
    
    public void hitEnter(WebElement element) {
    	isElementVisible(element).sendKeys(Keys.ENTER);
    }

}
