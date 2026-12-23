package tests;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;
import base.Base;
import pages.AccountLogin;
import pages.HeaderOptions;
import pages.MyAccountPage;

public class Login extends Base
{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp(Method method) throws IOException {
		
		driver = openBrowserAndApplicationURL();
		headerOptions = new HeaderOptions(driver);
		headerOptions.clickMyAccountDropMenu();   //==> Alternate code: //driver.findElement(By.xpath("//a[@title='My Account']")).click();
		accountLogin = headerOptions.clickLogin();  	
	}
	@AfterMethod
	void tearDown() 
	{	
		closedBrowser(driver);
	}
	@Test(priority = 1)
	public void  LoginWithApplicationUsingValidCredentials()
	{
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
		accountLogin.setEmail(prop.getProperty("validEmail"));
		accountLogin.setPassword(prop.getProperty("validPassword"));
		myAccountPage = accountLogin.clickLogingButton();
		Assert.assertTrue(myAccountPage.editYourAccountInformationIsDisplay());
	}
	@Test(priority = 2)
	public void  LoginWithApplicationUsingInvalidCredentials()
	{
		accountLogin.setEmail(CommonUtils.randomEmailGenerate());
		accountLogin.setPassword(CommonUtils.randomPasswordGenerate());
		myAccountPage = accountLogin.clickLogingButton();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(accountLogin.getPageLevelWarning(),expectedWarning);
	}
	@Test(priority = 4)
	public void  LoginWithApplicationUsingValidEmailAndInvalidPassword()
	{
		accountLogin.setEmail(prop.getProperty("validEmail"));
		accountLogin.setPassword(CommonUtils.randomPasswordGenerate());
		myAccountPage = accountLogin.clickLogingButton();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(accountLogin.getPageLevelWarning(),expectedWarning);
	}
	
	@Test(priority = 5)
	public void  LoginWithoutCredentials()
	{
		myAccountPage = accountLogin.clickLogingButton();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(accountLogin.getPageLevelWarning(),expectedWarning);
	}
	@Test(priority = 6)
	public void didWeNavigateToForgotPasswordPage()
	{
		forgotYourPasswordPage = accountLogin.clickOnFotgotPassword();
		Assert.assertTrue(forgotYourPasswordPage.didWeNavigateForgotYourPasswordPage());	
	}
	@Test(priority = 7)
	public void logingUsingKeyBoardKeys()
	{
		action = getActions(driver);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,23);
		action = typeTextUsingActions(action,prop.getProperty("validEmail"));
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = typeTextUsingActions(action,prop.getProperty("validPassword"));
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,2);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.ENTER,1);
		myAccountPage =new MyAccountPage(driver);
		Assert.assertTrue(myAccountPage.editYourAccountInformationIsDisplay());
	}
	@Test(priority = 8)
	public void verifyPlaceHolderOfFields()
	{
		accountLogin  = new AccountLogin(driver);
		Assert.assertEquals(accountLogin.getEmailPlaceholder(),"E-Mail Address");
		Assert.assertEquals(accountLogin.getPasswordPlaceholder(),"Password");
	}
	@Test(priority = 9)
	public void loginApplicationAndBrowseringBack()
	{
		accountLogin.setEmail(prop.getProperty("validEmail"));
		accountLogin.setPassword(prop.getProperty("validPassword"));
		myAccountPage = accountLogin.clickLogingButton();
		navigateBackToPreviousPage(driver);
		browserRefresh(driver);
		Assert.assertTrue(myAccountPage.editYourAccountInformationIsDisplay());
	}
	@Test(priority = 10)
	public void loggingOutFromTheApplicationAndBrowsingBackUsingBrowserBackButton()
	{
		accountLogin.setEmail(prop.getProperty("validEmail"));
		accountLogin.setPassword(prop.getProperty("validPassword"));
		myAccountPage = accountLogin.clickLogingButton();
		rightColumnOptions = myAccountPage.getRightColumnOptions();
		accountLogOut = rightColumnOptions.clickLogOutLink();
		navigateBackToPreviousPage(driver);
		browserRefresh(driver);		
	}
	@Test(priority = 11)
	public void loggingUsingInactiveCredential()
	{
		accountLogin.setEmail(prop.getProperty("inactiveEmail"));
		accountLogin.setPassword(prop.getProperty("validPassword"));
		myAccountPage = accountLogin.clickLogingButton();
		Assert.assertEquals(accountLogin.getPageLevelWarning(), "Warning: No match for E-Mail Address and/or Password.");
	}
	@Test(priority=12)
	public void verifyExceededLoginAttemptsWarningAfterFiveInvalidLogins() throws InterruptedException
	{
		String email = CommonUtils.randomEmailGenerate();	
		for(int i=1;i<=6;i++)
		{
			Thread.sleep(1000);
			accountLogin.loginToApplication(email,prop.getProperty("validPassword")+"@#$");
		}		
		Thread.sleep(10000);
		Assert.assertEquals(accountLogin.getPageLevelWarning(), "Warning: Your account has exceeded allowed number of login attempts. Please try again in 1 hour.");
			
	}
	@Test(priority = 13)
	public void checkPasswordFieldHideVisability()
	{
		Assert.assertEquals(accountLogin.getPassswordDOMAttribute("type"), "password");
	}
	@Test(priority = 14)
	public void checkPassWordCopiedOrNot() throws InterruptedException, IOException
	{
		accountLogin.setPassword(prop.getProperty("password"));		
		accountLogin.copyPassswordFromPasswordField();
		accountLogin.pasteCopiedText();
		Thread.sleep(5000);
		accountLogin.clickLogingButton();
		Assert.assertNotEquals(accountLogin.getPastedTextFromEmailField(), prop.getProperty("password"));
		Thread.sleep(5000);
	}
	@Test(priority = 15)
	public void verifyPasswordIsNotVisibleInPageSource() {
		String randomPassword = CommonUtils.randomPasswordGenerate();
		accountLogin.setPassword(randomPassword);	
		accountLogin.clickLogingButton();
		Assert.assertFalse(getPageSourceCode().contains(randomPassword));
	}
	@Test(priority = 16)
	public void verifyLoginAfterPasswordChange() throws IOException, InterruptedException {
		String[] credentials = getCredentialsUsingNewRegistation();
		String email = credentials[0];
		String password = credentials[1];
		String ChangePassword = "abcde";
		
		accountLogin.setEmail(email);
		accountLogin.setPassword(password);
		myAccountPage = accountLogin.clickLogingButton();
		changePassword = myAccountPage.clickChangeYourPasswordLink();
		changePassword.setPasswordField(ChangePassword);
		changePassword.setConfirmPasswordField(ChangePassword);
		myAccountPage = changePassword.clickContiueButton();
		rightColumnOptions = myAccountPage.getRightColumnOptions();
		accountLogOut = rightColumnOptions.clickLogOutLink();
		homeYourStorePage  = accountLogOut.clickContinueBtn();
		headerOptions = accountLogOut.getHeaderOptions();
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		//Login with updated credential -- ER-2
		accountLogin.setEmail(email);
		accountLogin.setPassword(ChangePassword);
		myAccountPage = accountLogin.clickLogingButton();
		Assert.assertTrue(myAccountPage.editYourAccountInformationIsDisplay());
		//Login With old credential
//		String warningMessage = "Warning: No match for E-Mail Address and/or Password.";
//		accountLogin.setEmail(email);
//		accountLogin.setPassword(password);
//		myAccountPage = accountLogin.clickLogingButton();
		
		Thread.sleep(5000);
	}
	
	@Test(priority = 19)
	public void verifyNavigationToDifferentPagesFromLoginPage() {
		//click On Phone Icon
		contactUs = headerOptions.clickPhoneIcon();
		Assert.assertTrue(contactUs.headingContactUsIsDisplay());
		navigateBackToPreviousPage(driver);
		
		accountLogin = headerOptions.clickHeartIcon();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
		
		shoppingCartPage = headerOptions.clickShopingCart();
		Assert.assertTrue(shoppingCartPage.didWeNavigateToShapingCart());
		navigateBackToPreviousPage(driver);
		
		//click CheckOut Link
		shoppingCartPage = headerOptions.clickcheckOutIcon();
		Assert.assertTrue(shoppingCartPage.didWeNavigateToShapingCart());
		navigateBackToPreviousPage(driver);
		//click CheckOut Link
		shoppingCartPage = headerOptions.clickCheckOutLink();
		Assert.assertTrue(shoppingCartPage.didWeNavigateToShapingCart());
		navigateBackToPreviousPage(driver);
		
		searchPage = headerOptions.clickSearchButton();
		Assert.assertTrue(searchPage.didWeNavigateToSearchPage());
		navigateBackToPreviousPage(driver);
	}
	@Test(priority=20)
	public void verifyDifferentWaysToNavigateToLoginPage() {
	    Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
	    rightColumnOptions = accountLogin.getRightColumnOptions();
	    accountLogin = rightColumnOptions.Clicklogin();
	    Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
	    registerPage = accountLogin.clickContinueButton();
	    accountLogin=registerPage.clickLoginPageLink();
	    Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
	}
	@Test(priority=21)
	public void verifyLoginPageBreadcrumbHeadingTitleAndURL() {
		Assert.assertEquals(getTitle(accountLogin.getDriver()),"Account Login"); //Title
		Assert.assertEquals(prop.getProperty("LoginURL"), getCurrentURL(accountLogin.getDriver())); //Title
		Assert.assertEquals(accountLogin.getFirstHeading(), "New Customer");
		Assert.assertEquals(accountLogin.getsecondHeading(),"Returning Customer");
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
	}
}
