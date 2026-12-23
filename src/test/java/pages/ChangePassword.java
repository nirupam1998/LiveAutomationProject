package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class ChangePassword extends RootPage {

	public ChangePassword(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="input-password")
	private WebElement passwordField;
	
	@FindBy(id="input-confirm")
	private WebElement confirmPasswordField;
	
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement continueBtn;
	
	public void setPasswordField(String password) {
		elementsUtilities.sendElementKeys(passwordField,password);
	}
	
	public void setConfirmPasswordField(String password) {
		elementsUtilities.sendElementKeys(confirmPasswordField,password);
	}
	
	public MyAccountPage clickContiueButton() {
		elementsUtilities.clickElement(continueBtn);
		return new MyAccountPage(driver);
	}

}
