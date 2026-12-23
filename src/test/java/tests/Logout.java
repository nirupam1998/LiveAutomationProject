package tests;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.HeaderOptions;


public class Logout extends Base{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp(Method method) throws IOException {
		
		driver = openBrowserAndApplicationURL();
		headerOptions = new HeaderOptions(driver);
//		headerOptions.clickMyAccountDropMenu();   //==> Alternate code: //driver.findElement(By.xpath("//a[@title='My Account']")).click();
//		accountLogin = headerOptions.clickLogin();  	
	}
	@AfterMethod
	void tearDown() 
	{	
		closedBrowser(driver);
	}
	@Test(priority=1)
	public void verifyLogoutFromMyAccountDropdown() {
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		myAccountPage = accountLogin.loginToApplication(prop.getProperty("validEmail"),prop.getProperty("validPassword"));
		headerOptions = myAccountPage.getHeaderOptions();
		headerOptions.clickMyAccountDropMenu();
		accountLogOut = headerOptions.cilckDropDownLogOutOption();
		Assert.assertTrue(accountLogOut.didWeNavigateToLogOutPage());
		headerOptions = accountLogOut.getHeaderOptions();
		headerOptions.clickMyAccountDropMenu();
		Assert.assertTrue(headerOptions.isLoginDropDownDisplay());		
		homeYourStorePage=accountLogOut.clickContinueBtn();
		Assert.assertEquals(getTitle(driver),"Your Store");
	}
	@Test(priority=2)
	public void verifySuccessfulLogoutUsingRightColumn() {
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		myAccountPage = accountLogin.loginToApplication(prop.getProperty("validEmail"),prop.getProperty("validPassword"));
		rightColumnOptions = myAccountPage.getRightColumnOptions();
		accountLogOut = rightColumnOptions.clickLogOutLink();
		Assert.assertTrue(accountLogOut.didWeNavigateToLogOutPage());
		headerOptions = accountLogOut.getHeaderOptions();
		headerOptions.clickMyAccountDropMenu();
		Assert.assertTrue(headerOptions.isLoginDropDownDisplay());		
		homeYourStorePage=accountLogOut.clickContinueBtn();
		Assert.assertEquals(getTitle(driver),"Your Store");
	}
	@Test(priority=4)
	public void verifyBrowserBackNavigationAfterLogout() {
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		myAccountPage = accountLogin.loginToApplication(prop.getProperty("validEmail"), prop.getProperty("validPassword"));
		headerOptions = myAccountPage.getHeaderOptions();
		headerOptions.clickMyAccountDropMenu();
		headerOptions.cilckDropDownLogOutOption();
		navigateBackToPreviousPage(driver);
		browserRefresh(driver);
		headerOptions.clickMyAccountDropMenu();
		Assert.assertTrue(headerOptions.isLoginDropDownDisplay());
	}
	@Test(priority=5)
	public void verifyLogoutOptionNotDisplayedBeforeLogin() {
		headerOptions.clickMyAccountDropMenu();
		Assert.assertFalse(headerOptions.isLogOutDropDownDisplay());
	}
	@Test(priority=6)
	public void verifyLogoutOptionNotDisplayedInRightColumnBeforeLogin() {
		headerOptions.clickMyAccountDropMenu();
		registerPage=headerOptions.clickRegisterOption();
		rightColumnOptions = registerPage.getRightColumnOptions();
		Assert.assertFalse(rightColumnOptions.isLogoutDisplay());
	}
	@Test(priority=8)
	public void verifyLoginImmediatelyAfterLogout() {
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		myAccountPage = accountLogin.loginToApplication(prop.getProperty("validEmail"), prop.getProperty("validPassword"));
		headerOptions.clickMyAccountDropMenu();
		accountLogOut = headerOptions.cilckDropDownLogOutOption();
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		myAccountPage = accountLogin.loginToApplication(prop.getProperty("validEmail"), prop.getProperty("validPassword"));
		Assert.assertTrue(myAccountPage.editYourAccountInformationIsDisplay());
	}
	@Test(priority = 9)
	public void verifyAccountLogoutPageHeadingTitleURLAndBreadcrumb() {
		headerOptions.clickMyAccountDropMenu();
		accountLogin = headerOptions.clickLogin();
		myAccountPage = accountLogin.loginToApplication(prop.getProperty("validEmail"), prop.getProperty("validPassword"));
		headerOptions.clickMyAccountDropMenu();
		accountLogOut = headerOptions.cilckDropDownLogOutOption();
		Assert.assertTrue(accountLogOut.didWeNavigateToLogOutPage());
		Assert.assertEquals(accountLogOut.getAccountLogoutHeading(), "Account Logout");
		Assert.assertEquals(prop.getProperty("LogoutURL"), getCurrentURL(driver));
		Assert.assertEquals(getTitle(driver),"Account Logout");
	}
	
}
