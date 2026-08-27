package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	WebDriver driver;
	public RegisterPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") private WebElement fristname;
	@FindBy(xpath="//input[@id='input-lastname']") private WebElement lastname;
	@FindBy(xpath="//input[@id='input-email']") private WebElement emailField;
	@FindBy(xpath="//input[@id='input-telephone']") private WebElement telephoneField;
	@FindBy(xpath="//input[@id='input-password']") private WebElement passwordField;
	@FindBy(xpath="//input[@id='input-confirm']") private WebElement confirmPasswordFileld;
	@FindBy(xpath="//input[@name='agree']") private WebElement  privacyPolicyField;
	@FindBy(xpath="//input[@value='Continue']") private WebElement continueButton;
	@FindBy(xpath="//label[normalize-space()='Yes']") private WebElement newsletterYES;
	
	//***   Warning Message ***//
	@FindBy(xpath = "//div[contains(text(),'First Name must be between 1 and 32 characters!')]") private WebElement fristNameWarning;
	@FindBy(xpath = "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]") private WebElement lastNameWarning;
	@FindBy(xpath = "//div[contains(text(),'E-Mail Address does not appear to be valid!')]") private WebElement emailWarning;
	@FindBy(xpath = "//div[contains(text(),'Telephone must be between 3 and 32 characters!')]") private WebElement telePhoneWarning;
	@FindBy(xpath= "//div[contains(text(),'Password must be between 4 and 20 characters!')]") private WebElement passwordWarning;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") private WebElement privacyPolicyWarning;
	
	public String getFirstNameWarning() {
		return fristNameWarning.getText();
	}

	public String getLastNameWarning() {
		return lastNameWarning.getText();
	}

	public String getEmailWarning() {
		return emailWarning.getText();
	}
	public String getTelephoneWarning() {
		return telePhoneWarning.getText();
	}
	public String getPasswordWarning() {
		return passwordWarning.getText();
	}
	public String getprivacyPolicyWarning() {
		return privacyPolicyWarning.getText();
	}
	//===========================================//
	public void selectPrivacyPolicy() {
		privacyPolicyField.click();
	}
	public AccountSuccess clickContinueButton() {
		continueButton.click();
		return new AccountSuccess(driver);
	}
	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}
	public void enterConfirmPassword(String confirmPassword) {
		confirmPasswordFileld.sendKeys(confirmPassword);
	}
	
	public void enterFristName(String fname) {
		fristname.sendKeys(fname);
	}

	public void enterLastName(String lname) {
		lastname.sendKeys(lname);
	}

	public void enterEmail(String email) {
		emailField.sendKeys(email);
	}

	public void enterTelephone(String telephone) {
		telephoneField.sendKeys(telephone);
	}
	public void selectNewsletterAsYES()
	{
		newsletterYES.click();
	}
}
