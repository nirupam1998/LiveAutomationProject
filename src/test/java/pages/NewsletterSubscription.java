package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import pages.root.RootPage;

public class NewsletterSubscription extends RootPage {
	//WebDriver driver;
	NewsletterSubscription(WebDriver driver)
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//input[@name='newsletter'][@value='1']") private WebElement newsletterSubscriptionYES;
	@FindBy(xpath = "//input[@value='0']") private WebElement newsletterSubscriptionNO;
	
	public boolean IsNewsletterSubscriptionYES()
	{
		return elementsUtilities.elementIsSelected(newsletterSubscriptionYES);  //return newsletterSubscriptionYES.isSelected();
	}
	public boolean IsNewsletterSubscriptionNO()
	{
		return elementsUtilities.elementIsSelected(newsletterSubscriptionNO);  //return newsletterSubscriptionNO.isSelected();
	}
}
