package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewsletterSubscription {
	WebDriver driver;
	NewsletterSubscription(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//label[normalize-space()='Yes']") private WebElement newsletterSubscriptionYES;
	
	public boolean IsNewsletterSubscriptionYES()
	{
		return newsletterSubscriptionYES.isSelected();
	}
}
