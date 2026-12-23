package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class AccountLogOut extends RootPage {
	
	@FindBy(xpath = "//a[normalize-space()='Logout']") private WebElement logOutNavigationLink;
	@FindBy(linkText="Continue") private WebElement continueBtn;
	@FindBy(xpath="//h1[normalize-space()='Account Logout']") private WebElement accountLogoutHeading;
	@FindBy(xpath="//a[normalize-space()='Logout']") private WebElement logoutBreadCum;
	
	public AccountLogOut(WebDriver driver)
	{
		super(driver);
	}
	
	public boolean didWeNavigateToLogOutPage()
	{
		return elementsUtilities.elelemtIsDisplayed(logoutBreadCum);
	}
	
	public HomeYourStorePage clickContinueBtn() {
		elementsUtilities.clickElement(continueBtn);
		return new HomeYourStorePage(driver);
	}
	
	public String getAccountLogoutHeading() {
		return elementsUtilities.getElementText(accountLogoutHeading);
	}
	
}
