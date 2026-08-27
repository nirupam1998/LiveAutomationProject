package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage 
{
	WebDriver driver;
	MyAccountPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//a[normalize-space()='Edit your account information']")
	private WebElement editYourAccountInformationLink;
	
	@FindBy(xpath = "//a[normalize-space()='Subscribe / unsubscribe to newsletter']") private WebElement newsletterOption;
	
	public boolean editYourAccountInformationIsDisplay()
	{
		return editYourAccountInformationLink.isDisplayed();
	}
	
	public NewsletterSubscription clickNewsletterLink()
	{
		newsletterOption.click();
		return new NewsletterSubscription(driver);
	}
}
