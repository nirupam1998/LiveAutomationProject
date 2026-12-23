package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class FooterPage extends RootPage {
	
	@FindBy(xpath = "//a[normalize-space()='Contact Us']") private WebElement ContactUsLink;
	public FooterPage(WebDriver driver) {
		super(driver);
	}
	
	public ContactUs clickContactUs()
	{
		elementsUtilities.clickElement(ContactUsLink); //ContactUsLink.click();
		return new ContactUs(driver);
	}
	
	
}
