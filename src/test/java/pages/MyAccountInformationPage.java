package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class MyAccountInformationPage extends RootPage {
	
	@FindBy(xpath = "//input[@id='input-firstname']")
	public WebElement firstName;
	@FindBy(xpath = "//input[@id='input-lastname']")
	public WebElement lastName;
	@FindBy(xpath = "//input[@id='input-email']")
	public WebElement email;
	@FindBy(xpath = "//input[@id='input-telephone']")
	public WebElement telephone;
	
	public MyAccountInformationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//h1[normalize-space()='My Account Information']")
	public WebElement myAccountInformationHeading;

	public boolean myAccountInformationHeadingIsDisplay() {
		return elementsUtilities.elelemtIsDisplayed(myAccountInformationHeading);  //return myAccountInformationHeading.isDisplayed();
	}

	public WebElement getFirstName() {
		return firstName;
	}
	public WebElement getLastName() {
		return lastName;
	}
	public WebElement getEmail() {
		return email;
	}
	public WebElement getTelephone()
	{
		return telephone;
	}
}
