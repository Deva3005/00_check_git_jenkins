package Pages;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Google.Page_1_GoogleSearch;
import base.BaseTest;

public class TC_001_GoogleSearch extends BaseTest {

	Page_1_GoogleSearch page;

	@BeforeClass
	public void setPageObject() {
		page = new Page_1_GoogleSearch(driver);
	}

	@Test
	public void checkGoogleSearch() {
		page.page_1_SearchWords();
	}
}
