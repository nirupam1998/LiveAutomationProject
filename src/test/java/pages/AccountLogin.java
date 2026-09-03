package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import pages.root.RootPage;

public class AccountLogin extends RootPage{
	//WebDriver driver;
	AccountLogin(WebDriver driver) {
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//a[normalize-space()='Continue']") private WebElement continueButton;
	public RegisterPage clickContinueButton()
	{
		continueButton.click();
		//return new RegisterPage(driver);
		return new RegisterPage(getDriver());
	}
}
