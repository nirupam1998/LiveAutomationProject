package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class SearchPage extends RootPage{

	public SearchPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//a[normalize-space()='Search']") private WebElement searchBreadcumLink;
	@FindBy(xpath="//div[@class='caption']//h4//a") private WebElement existingProduct;
	@FindBy(xpath="//p[contains(text(),'There is no product that matches the search criter')]") private WebElement noProductMatch;
	
	public boolean existingProductIsDisplay() {
		return elementsUtilities.elelemtIsDisplayed(existingProduct);
	}
	public boolean didWeNavigateToSearchPage() {
		return elementsUtilities.elelemtIsDisplayed(searchBreadcumLink); 
	}
	
	public String noProductMatchMessage() {
		return elementsUtilities.getElementText(noProductMatch);
	}
}
