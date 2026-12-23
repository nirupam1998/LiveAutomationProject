package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class AccountLogin extends RootPage{
	//WebDriver driver;
	public AccountLogin(WebDriver driver) {
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//a[normalize-space()='Continue']") private WebElement continueButton;
	@FindBy(xpath = "//div[@id='account-login']//li[3]") private WebElement loginBreadcum;
	@FindBy(xpath="//input[@id='input-email']") private WebElement emailField;
	@FindBy(xpath="//input[@id='input-password']") private WebElement passwordField;
	@FindBy(xpath="//input[@value='Login']") private WebElement loginBtn;
	@FindBy(xpath="//div[@class='form-group']//a[normalize-space()='Forgotten Password']") private WebElement forgotPasswordLink;
	@FindBy(xpath="//h2[normalize-space()='New Customer']") private WebElement firstHeading;
	@FindBy(xpath="//h2[normalize-space()='Returning Customer']") private WebElement secondHeading;
	
	public String getFirstHeading() {
		return elementsUtilities.getElementText(firstHeading);
	}
	public String getsecondHeading() {
		return elementsUtilities.getElementText(secondHeading);
	}
	public ForgotYourPasswordPage clickOnFotgotPassword()
	{
		 elementsUtilities.clickElement(forgotPasswordLink);
		 return new ForgotYourPasswordPage(driver);
	}
	
	
	
	public MyAccountPage clickLogingButton()
	{
		elementsUtilities.clickElement(loginBtn);
		return new MyAccountPage(getDriver());
	}
	
	public RegisterPage clickContinueButton()
	{
		elementsUtilities.clickElement(continueButton);  //continueButton.click();
		//return new RegisterPage(driver);
		return new RegisterPage(getDriver());
	}
	public boolean loginBreadcumIsDisplay()
	{
		return elementsUtilities.elelemtIsDisplayed(loginBreadcum); //return loginBreadcum.isDisplayed();
	}
	
	public void setEmail(String email)
	{
		elementsUtilities.sendElementKeys(emailField, email);
		//emailField.sendKeys(email);
		
	}
	public void setPassword(String password)
	{
		elementsUtilities.sendElementKeys(passwordField, password);
		//passwordField.sendKeys(password);
	}
	// **** PlaceHolder Method ****//
	public String getEmailPlaceholder() {
		return elementsUtilities.getElementDomAttribute(emailField,"placeholder");
	}
	public String getPasswordPlaceholder() {
		return elementsUtilities.getElementDomAttribute(passwordField,"placeholder");
	}
	
	public MyAccountPage loginToApplication(String email,String password) {
		elementsUtilities.sendElementKeys(emailField,email);
		elementsUtilities.sendElementKeys(passwordField,password);
		elementsUtilities.clickElement(loginBtn);
		return new MyAccountPage(driver);
	}
	public String getPassswordDOMAttribute(String property)
	{
		return elementsUtilities.getElementDomAttribute(passwordField, property);
	}
	
	public void copyPassswordFromPasswordField() {
		elementsUtilities.clickElement(passwordField);
		elementsUtilities.copyingTeaxtUsingKeboardKey();
	}
	public void pasteCopiedText() {
		elementsUtilities.clickElement(emailField);
		elementsUtilities.pasteTextUsingKeboardAction();
//		Actions action = new Actions(driver);
//		action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();
	}
	public String getPastedTextFromEmailField()
	{
		return elementsUtilities.getElementDomAttribute(emailField, "value");
	}
}
