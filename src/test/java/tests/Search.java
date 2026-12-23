package tests;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.HeaderOptions;

public class Search extends Base {
	WebDriver driver;
	@BeforeMethod
	public void setUp(Method method) throws IOException {
		
		driver = openBrowserAndApplicationURL();
		headerOptions = new HeaderOptions(driver);

	}
	@AfterMethod
	void tearDown() 
	{	
		closedBrowser(driver);
	}
	@Test(priority=1)
	public void verifySearchWithExistingProductName() {
		headerOptions.setSearchBoxFieldValue(prop.getProperty("existingProduct"));
		searchPage = headerOptions.clickSearchButton();
		Assert.assertTrue(searchPage.didWeNavigateToSearchPage());
		Assert.assertTrue(searchPage.existingProductIsDisplay());
	}
	@Test(priority=2)
	public void verifySearchingWithNonExistingProductName() {
		headerOptions.setSearchBoxFieldValue(prop.getProperty("NonExistingProduct"));
		searchPage = headerOptions.clickSearchButton();
		Assert.assertTrue(searchPage.didWeNavigateToSearchPage());
		Assert.assertEquals(searchPage.noProductMatchMessage(), "There is no product that matches the search criteria.");
	}
	
}
