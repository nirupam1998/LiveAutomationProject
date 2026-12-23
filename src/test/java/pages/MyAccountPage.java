package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class MyAccountPage extends RootPage
{
	//WebDriver driver;
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//a[normalize-space()='Edit your account information']")
	private WebElement editYourAccountInformationLink;
	
	@FindBy(xpath = "//a[normalize-space()='Subscribe / unsubscribe to newsletter']") private WebElement newsletterOption;
	
	@FindBy(linkText = "Change your password")
	private WebElement ChangeYourPassword;
	
	public boolean editYourAccountInformationIsDisplay()
	{
		return elementsUtilities.elelemtIsDisplayed(editYourAccountInformationLink); //return editYourAccountInformationLink.isDisplayed();
	}
	
	public NewsletterSubscription clickNewsletterLink()
	{
		elementsUtilities.clickElement(newsletterOption);    //newsletterOption.click();
		//return new NewsletterSubscription(driver);
		return new NewsletterSubscription(getDriver());
	}
	
	public MyAccountInformationPage clickEditYourAccountInformationLink()
	{
		elementsUtilities.clickElement(editYourAccountInformationLink);  //editYourAccountInformationLink.click();
		return new MyAccountInformationPage(getDriver());
	}
	
	public ChangePassword clickChangeYourPasswordLink() {
		elementsUtilities.clickElement(ChangeYourPassword);
		return new ChangePassword(getDriver());
	}
}
