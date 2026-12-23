package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import pages.root.RootPage;

public class ForgotYourPasswordPage extends RootPage {
	
	@FindBy(xpath="//ul[@class='breadcrumb']//a[normalize-space()='Forgotten Password']") private WebElement forgotPasswordBreadcum;

	public ForgotYourPasswordPage(WebDriver driver) {
		super(driver);
	}
	
	public boolean didWeNavigateForgotYourPasswordPage()
	{
		return elementsUtilities.elelemtIsDisplayed(forgotPasswordBreadcum);
	}
}
