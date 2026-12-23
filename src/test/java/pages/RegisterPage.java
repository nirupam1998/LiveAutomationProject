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
	@FindBy(xpath="//a[normalize-space()='login page']") private WebElement loginPageLink;
	//***   Warning Message ***//
	@FindBy(xpath = "//div[contains(text(),'First Name must be between 1 and 32 characters!')]") private WebElement fristNameWarning;
	@FindBy(xpath = "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]") private WebElement lastNameWarning;
	@FindBy(xpath = "//div[contains(text(),'E-Mail Address does not appear to be valid!')]") private WebElement emailWarning;
	@FindBy(xpath = "//div[contains(text(),'Telephone must be between 3 and 32 characters!')]") private WebElement telePhoneWarning;
	@FindBy(xpath= "//div[contains(text(),'Password must be between 4 and 20 characters!')]") private WebElement passwordWarning;
	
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
	@FindBy(xpath = "//h1[normalize-space()='Register Account']")
	private WebElement heading;
	@FindBy(xpath = "//ul[@class='breadcrumb']//a[normalize-space()='Register']")
	private WebElement breadcrumb;
	
	public AccountLogin clickLoginPageLink() {
		elementsUtilities.clickElement(loginPageLink);
		return new AccountLogin(driver);
	}
	public String getBreadcrumb()
	{
		//return breadcrumb.getText();
		return elementsUtilities.getElementText(breadcrumb);
	}
	
	public String getHeading() {
		//return heading.getText();
		return elementsUtilities.getElementText(heading);
	}
	public String getPassswordDOMAttribute(String property) {
		//return passwordField.getDomAttribute(property);
		return elementsUtilities.getElementDomAttribute(passwordField, property);
	}

	public String getConfirmPassswordDOMAttribute(String property) {
		//return confirmPasswordFileld.getDomAttribute(property);
		return elementsUtilities.getElementDomAttribute(confirmPasswordFileld,property);
	}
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
	//================ Warning Message ======================//
	public String getConfirmPasswordWarning()
	{
		//return confirmPasswordWarning.getText();
		return elementsUtilities.getElementText(confirmPasswordWarning);
	}
	public String getFirstNameWarning() {
		//return fristNameWarning.getText();
		return elementsUtilities.getElementText(fristNameWarning);
	}

	public String getLastNameWarning() {
		//return lastNameWarning.getText();
		return elementsUtilities.getElementText(lastNameWarning);
	}

	public String getEmailWarning() {
		//return emailWarning.getText();
		return elementsUtilities.getElementText(emailWarning);
	}
	public String getTelephoneWarning() {
		//return telePhoneWarning.getText();
		return elementsUtilities.getElementText(telePhoneWarning);
	}
	public String getPasswordWarning() {
		//return passwordWarning.getText();
		return elementsUtilities.getElementText(passwordWarning);
	}
	
	public String getEmailValidationMessage() {
		//return emailField.getAttribute("validationMessage");
		return elementsUtilities.getElementText(emailField);
	}
	
	/* ========== Placeholder methods ================ */
	
	public String getFirstNamePlaceholder() {
		//return fristname.getDomAttribute("placeholder");
		return elementsUtilities.getElementDomAttribute(fristname,"placeholder");
	}
	public String getLastNamePlaceholder() {
		//return lastname.getDomAttribute("placeholder");
		return elementsUtilities.getElementDomAttribute(lastname,"placeholder");
	}
	public String getEmailPlaceholder() {
		//return emailField.getDomAttribute("placeholder");
		return elementsUtilities.getElementDomAttribute(emailField,"placeholder");
	}
	public String getPasswordPlaceholder() {
		//return passwordField.getDomAttribute("placeholder");
		return elementsUtilities.getElementDomAttribute(passwordField,"placeholder");
	}
	public String getConfirmPasswordPlaceholder() {
		//return confirmPasswordFileld.getDomAttribute("placeholder");
		return elementsUtilities.getElementDomAttribute(confirmPasswordFileld,"placeholder");
	}
	public String getTelephonePlaceholder() {
		//return telephoneField.getDomAttribute("placeholder");
		return elementsUtilities.getElementDomAttribute(telephoneField,"placeholder");
	}
	//================Clear Field ===========================//
	public void clearEmailField() {
		//emailField.clear();
		elementsUtilities.clearTextFroElement(emailField);
	}
	public void clearFirstname() {
		//fristname.clear();
		elementsUtilities.clearTextFroElement(fristname);
	}
	public void clearLastname() {
		elementsUtilities.clearTextFroElement(lastname);  //lastname.clear();
	}
	public void clearTelephone() {
		elementsUtilities.clearTextFroElement(telephoneField);  //telephoneField.clear();
	}
	//=========
	public boolean didWeNavigateToRegisterPage()
	{
		//return registerBreadcum.isDisplayed();
		return elementsUtilities.elelemtIsDisplayed(registerBreadcum);
	}
	public void selectPrivacyPolicy() {
		//privacyPolicyField.click();
		elementsUtilities.clickElement(privacyPolicyField);
	}
	public boolean PrivacyPolicyIsSelected() {
		//return privacyPolicyField.isSelected();
		return elementsUtilities.elementIsSelected(privacyPolicyField);
	}
	public AccountSuccess clickContinueButton() {
		elementsUtilities.clickElement(continueButton);  //continueButton.click();
		//return new AccountSuccess(driver);
		return new AccountSuccess(getDriver());
	}
	public void enterPassword(String password) {
		//passwordField.sendKeys(password);
		elementsUtilities.sendElementKeys(passwordField, password);
	}
	public void enterConfirmPassword(String confirmPassword) {
		elementsUtilities.sendElementKeys(confirmPasswordFileld, confirmPassword); //confirmPasswordFileld.sendKeys(confirmPassword);
	}
	
	public void enterFristName(String fname) {
		//fristname.sendKeys(fname);
		elementsUtilities.sendElementKeys(fristname, fname);
	}

	public void enterLastName(String lname) {
		//lastname.sendKeys(lname);
		elementsUtilities.sendElementKeys(lastname,lname);
	}

	public void enterEmail(String email) {
		elementsUtilities.sendElementKeys(emailField,email);  //emailField.sendKeys(email);
	}

	public void enterTelephone(String telephone) {
		elementsUtilities.sendElementKeys(telephoneField, telephone); //telephoneField.sendKeys(telephone);
	}
	public void selectNewsletterAsYES()
	{
		elementsUtilities.clickElement(newsletterYES);     //newsletterYES.click();
	}
	public void selectNewsletterAsNO()
	{
		elementsUtilities.clickElement(newsletterNo);  //newsletterNo.click();
	}
	//=========Get WebElement ==============
	public WebElement getFirstName() {
		return fristname;
	}

	public WebElement getLastName() {
		return lastname;
	}

	public WebElement getEmail() {
		return emailField;
	}
	public WebElement getTelephone() {
		return telephoneField;
	}
	//=========Get CSS Properties ==============
	public String getFirstNameCSSProperty(String property) {
		//return fristname.getCssValue(property);
		return elementsUtilities.getCSSPropertyValues(fristname, property);
	}
	public String getLastNameCSSProperty(String property) {
		//return lastname.getCssValue(property);
		return elementsUtilities.getCSSPropertyValues(lastname, property);
	}
	public String getEmailCSSProperty(String property) {
		//return lastname.getCssValue(property);
		return elementsUtilities.getCSSPropertyValues(lastname, property);
	}
	public String getTelephoneCSSProperty(String property) {
		//return telephoneField.getCssValue(property);
		return elementsUtilities.getCSSPropertyValues(telephoneField, property);
	}
}
