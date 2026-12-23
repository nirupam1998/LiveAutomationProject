package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class ContactUs extends RootPage{
	@FindBy(xpath="//h1[normalize-space()='Contact Us']")
	private WebElement headingContactUs;
	
	public ContactUs(WebDriver driver) {
		super(driver);
	}
	public boolean headingContactUsIsDisplay() {
		return elementsUtilities.elelemtIsDisplayed(headingContactUs);  //return headingContactUs.isDisplayed();
	}
}
