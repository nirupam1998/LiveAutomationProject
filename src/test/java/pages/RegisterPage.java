package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class RegisterPage extends RootPage
{
	//WebDriver driver;
	public RegisterPage(WebDriver driver)
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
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
	@FindBy(xpath="//label[normalize-space()='No']") private WebElement newsletterNo;
	@FindBy(xpath = "//ul[@class='breadcrumb']//a[normalize-space()='Register']") WebElement registerBreadcum;
	//***   Warning Message ***//
	@FindBy(xpath = "//div[contains(text(),'First Name must be between 1 and 32 characters!')]") private WebElement fristNameWarning;
	@FindBy(xpath = "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]") private WebElement lastNameWarning;
	@FindBy(xpath = "//div[contains(text(),'E-Mail Address does not appear to be valid!')]") private WebElement emailWarning;
	@FindBy(xpath = "//div[contains(text(),'Telephone must be between 3 and 32 characters!')]") private WebElement telePhoneWarning;
	@FindBy(xpath= "//div[contains(text(),'Password must be between 4 and 20 characters!')]") private WebElement passwordWarning;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") private WebElement pageLvevelWarning;
	@FindBy(xpath = "//div[text() = 'Password confirmation does not match password!']") private WebElement confirmPasswordWarning;
	
	// **  level of Input Field ***//
	@FindBy(xpath = "//label[normalize-space()='First Name']")
	private WebElement fristNameFieldLevelElement;
	@FindBy(xpath = "//label[normalize-space()='Last Name']")
	private WebElement lastNameFieldLevelElement;
	@FindBy(xpath = "//label[normalize-space()='E-Mail']")
	private WebElement emailFieldLevelElement;
	@FindBy(xpath = "//label[normalize-space()='Telephone']")
	private WebElement telephoneFieldLevelElement;
	@FindBy(xpath = "//label[normalize-space()='Password']")
	private WebElement passwordFieldLevelElement;
	@FindBy(xpath = "//label[normalize-space()='Password Confirm']")
	private WebElement confirmPasswordFieldLevelElement;
	// **  level of Input Field function ***//
	public WebElement getFristNameFieldLevelElement() {
		return fristNameFieldLevelElement;
	}
	public WebElement getLastNameFieldLevelElement() {
		return lastNameFieldLevelElement;
	}
	public WebElement getEmailFieldLevelElement() {
		return emailFieldLevelElement;
	}
	public WebElement getTelephoneFieldLevelElement() {
		return telephoneFieldLevelElement;
	}
	public WebElement getPasswordFieldLevelElement() {
		return passwordFieldLevelElement;
	}
	public WebElement getConfirmPasswordFieldLevelElement() {
		return confirmPasswordFieldLevelElement;
	}
	//======================================//
	public String getConfirmPasswordWarning()
	{
		return confirmPasswordWarning.getText();
	}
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
	public String getPageLevelWarning() {
		return pageLvevelWarning.getText();
	}
	public String getEmailValidationMessage() {
		return emailField.getAttribute("validationMessage");
	}
	
	/* ========== Placeholder methods ================ */
	
	public String getFirstNamePlaceholder() {
		return fristname.getDomAttribute("placeholder");
	}
	public String getLastNamePlaceholder() {
		return lastname.getDomAttribute("placeholder");
	}
	public String getEmailPlaceholder() {
		return emailField.getDomAttribute("placeholder");
	}
	public String getPasswordPlaceholder() {
		return passwordField.getDomAttribute("placeholder");
	}
	public String getConfirmPasswordPlaceholder() {
		return confirmPasswordFileld.getDomAttribute("placeholder");
	}
	public String getTelephonePlaceholder() {
		return telephoneField.getDomAttribute("placeholder");
	}
	//===========================================//
	public void clearEmailField()
	{
		emailField.clear();
	}
	public boolean didWeNavigateToRegisterPage()
	{
		return registerBreadcum.isDisplayed();
	}
	public void selectPrivacyPolicy() {
		privacyPolicyField.click();
	}
	public AccountSuccess clickContinueButton() {
		continueButton.click();
		//return new AccountSuccess(driver);
		return new AccountSuccess(getDriver());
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
	public void selectNewsletterAsNO()
	{
		 newsletterNo.click();
	}
}
