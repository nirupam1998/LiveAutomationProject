package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class ShoppingCartPage extends RootPage{

	@FindBy(xpath="//a[contains(text(),'Shopping Cart')]") private WebElement shoppingCartBreadcum;
	
	public ShoppingCartPage(WebDriver driver) {
		super(driver);
	}
	public boolean didWeNavigateToShapingCart() {
		return elementsUtilities.elelemtIsDisplayed(shoppingCartBreadcum);
		
	}
}
