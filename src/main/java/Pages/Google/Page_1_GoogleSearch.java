package Pages.Google;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.base;

public class Page_1_GoogleSearch extends base{

	public Page_1_GoogleSearch(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@name='q']")
	WebElement searchBox;
	
	public void page_1_SearchWords() {
		clickElement(searchBox);
		sendTexttoElement(searchBox, "dragon");
		hitEnter(searchBox);
	}

}
