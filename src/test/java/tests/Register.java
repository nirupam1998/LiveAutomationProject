package tests;

import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.CommonUtils;
import base.Base;
import pages.AccountSuccess;
import pages.HeaderOptions;
import pages.RightColumnOptions;



public class Register extends Base
{
	WebDriver driver;
		
	@AfterMethod
	void tearDown()
	{	
		closedBrowser(driver);
	}
	@BeforeMethod
	public void setUp(Method method) throws IOException {
		if (method.getName().equals("amazonEmailVarification")
				/* || method.getName().equals("differentWaysOfNavigateRegisterAccountPage") */
				|| method.getName().equals("ResgisterUserStoreInDB")) {
			return;
		}
		driver = openBrowserAndApplicationURL();

		headerOptions = new HeaderOptions(driver);
		headerOptions.clickMyAccountDropMenu();   //==> Alternate code: //driver.findElement(By.xpath("//a[@title='My Account']")).click();
		registerPage = headerOptions.clickRegisterOption();  //==> Alternate code: //driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();	
	}
	
	@Test(priority = 1)
	public void verifyRegisteringWithMandatoryFields()
	 {
		 
		 
//		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); // Email
//		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		 driver.findElement(By.xpath("//input[@name='agree']")).click();
//		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectPrivacyPolicy();
		registerPage.clickContinueButton();
		
		//Assert.assertEquals(driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).isDisplayed(), true); //log out button check
		accountSuccess = new AccountSuccess(driver);
		Assert.assertTrue(accountSuccess.logoutIsDisplay());
		
		//Success display check
		//Assert.assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Success']")).isDisplayed());
		Assert.assertTrue(accountSuccess.breacumSuccessIsDisplay());
		
		String ExpectedHeading = "Your Account Has Been Created!";
		//Assert.assertEquals(driver.findElement(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']")).getText(), ExpectedHeading);
		Assert.assertEquals(accountSuccess.getHeading(),ExpectedHeading);
		
		String ExpectedMessageOne = "Congratulations! Your new account has been successfully created!";
		String ExpectedMessageTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String ExpectedMessageThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String ExpectedMessageFour = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";
		// Collect actual messages from the page
		//List<WebElement> temp = driver.findElements(By.xpath("//div[@id='content']/p"));
		List<WebElement> temp = accountSuccess.listOfMessages();
		
		// Convert WebElements to Strings
		List<String> actualMessages = new ArrayList<>();
		for (WebElement el : temp) {
		    actualMessages.add(el.getText().trim());
		}
		// Compare one by one
		Assert.assertEquals(actualMessages.get(0), ExpectedMessageOne);
		Assert.assertEquals(actualMessages.get(1), ExpectedMessageTwo);
		Assert.assertEquals(actualMessages.get(2), ExpectedMessageThree);
		Assert.assertEquals(actualMessages.get(3), ExpectedMessageFour);
		
		//Click Continue Button in success page
		myaccountPage = accountSuccess.clickContinue();
		//Edit your account information is display or not
		Assert.assertTrue(myaccountPage.editYourAccountInformationIsDisplay());
	 }
	@Test(priority  = 2,enabled = false)
	public static void amazonEmailVarification()
	{
		
		// ------------------------------------------------------------------
        // 1. SELENIUM STEP: Trigger the automated email
        // ------------------------------------------------------------------
        WebDriver driver = new ChromeDriver();
        try {
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            
	            // Navigate to your application page that fires the automated email
	            driver.get("https://www.amazon.in/"); 
	            driver.manage().window().maximize();
	            driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();
	            driver.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys("majumdarnirupam1998@gmail.com");
	            driver.findElement(By.xpath("//input[@type='submit']")).click();
	            Thread.sleep(5000);
	            driver.findElement(By.xpath("//a[@id='auth-fpp-link-bottom']")).click();
	            driver.findElement(By.xpath("//input[@id='continue']")).click();
	            System.out.println("Selenium triggered the email action. Waiting for email to arrive...");
	            
	            //Give Gmail 5-10 seconds to process and deliver the email
	            Thread.sleep(8000); 

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
          driver.quit(); // Close Selenium browser session
        }

        // ------------------------------------------------------------------
        // 2. IMAP STEP: Fetch and print email details from Gmail
        // ------------------------------------------------------------------
        CommonUtils.readLatestEmailUsingIMAP();

	}
	
	@Test(priority = 3)
	public void registerWithAllFields()
	{
		
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); //Email
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		driver.findElement(By.xpath("//label[normalize-space()='Yes']")).click();
//		driver.findElement(By.xpath("//input[@name='agree']")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();	
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectNewsletterAsYES();
		registerPage.selectPrivacyPolicy();
		accountSuccess = registerPage.clickContinueButton();		
		
		//ER-1
		
		Assert.assertTrue(accountSuccess.logoutIsDisplay()); //Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed()); // check logout button
		//Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Success']")).isDisplayed()); //check Success button
		Assert.assertTrue(accountSuccess.breacumSuccessIsDisplay());
		String expectedHeading = "Your Account Has Been Created!";
		//Assert.assertEquals(driver.findElement(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']")).getText(),expectedHeading); //Heading
		Assert.assertEquals(accountSuccess.getHeading(),expectedHeading);
		
		//ER-2
		//click Continue button in Account Success page
		//driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();		
		myaccountPage = accountSuccess.clickContinue();
		//***** Edit your account information link present or not checking *****//
		//Assert.assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Edit your account information']")).isDisplayed()); //Edit your account information --> link Display
		Assert.assertTrue(myaccountPage.editYourAccountInformationIsDisplay());
	}
	@Test(priority = 4)
	public void proprtNotificationForMandatoryFields()
	{
		// *** Click Register Page Continue Button ****//
		//driver.findElement(By.xpath("//input[@value='Continue']")).click();
		registerPage.clickContinueButton();
		
		String expectedWarnningOfFirstName = "First Name must be between 1 and 32 characters!";
		String expectedWarnningOfLastName = "Last Name must be between 1 and 32 characters!";
		String expectedWarnningOfEmail = "E-Mail Address does not appear to be valid!";
		String expectedWarnningOfTeliphone = "Telephone must be between 3 and 32 characters!";
		String expectedWarnningOfPassword = "Password must be between 4 and 20 characters!";
		//String expectedWarnningOfConfirmPassword = "";
		String expectedWarnningOfPrivacyPolicy = "Warning: You must agree to the Privacy Policy!";
		
		// *** Check First Name Warning ****//
		//Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]")).getText(), expectedWarnningOfFirstName);
		Assert.assertEquals(registerPage.getFirstNameWarning(), expectedWarnningOfFirstName);
		
		//Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")).getText(), expectedWarnningOfLastName);	
		Assert.assertEquals(registerPage.getLastNameWarning(), expectedWarnningOfLastName);
		
		//Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText(), expectedWarnningOfEmail); 
		Assert.assertEquals(registerPage.getEmailWarning(), expectedWarnningOfEmail);
		
		//Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")).getText(), expectedWarnningOfTeliphone);
		Assert.assertEquals(registerPage.getTelephoneWarning(),expectedWarnningOfTeliphone);
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Password must be between 4 and 20 characters!')]")).getText(), expectedWarnningOfPassword);
		Assert.assertEquals(registerPage.getPasswordWarning(),expectedWarnningOfPassword);
		
		//Assert.assertEquals(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText(), expectedWarnningOfPrivacyPolicy);
		Assert.assertEquals(registerPage.getPageLevelWarning() ,expectedWarnningOfPrivacyPolicy);
		
	}
	@Test(priority = 5)
	public void registerWithNewsletterFieldYes()
	{	
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate());
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		driver.findElement(By.xpath("//label[normalize-space()='Yes']")).click();
//		driver.findElement(By.xpath("//input[@name='agree']")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectNewsletterAsYES();
		registerPage.selectPrivacyPolicy();
		accountSuccess = registerPage.clickContinueButton();
		
		// Click Account Success Page Continue Button
		//driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		myaccountPage = accountSuccess.clickContinue();
		
		//Click My Account page Newsletter link
		//driver.findElement(By.xpath("//a[normalize-space()='Subscribe / unsubscribe to newsletter']")).click();
		newsletterSubscription = myaccountPage.clickNewsletterLink();
		// check Subscribe as YES in Newsletter Subscription page 
		//Assert.assertTrue(driver.findElement(By.xpath("//input[@name=\"newsletter\"][@value=\"1\"]")).isSelected());
		
		Assert.assertTrue(newsletterSubscription.IsNewsletterSubscriptionYES());
	}
	@Test(priority = 6)
	public void registerWithNewsletterFieldYes2()
	{	
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate());
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
//		driver.findElement(By.xpath("//input[@name='agree']")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectNewsletterAsNO();
		registerPage.selectPrivacyPolicy();
		accountSuccess = registerPage.clickContinueButton();
		
		/* click continue button in account success page */
		//driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		myaccountPage = accountSuccess.clickContinue();
		
		/* click "Subscribe / unsubscribe to newsletter" link in My Account page */
		//driver.findElement(By.xpath("//a[normalize-space()='Subscribe / unsubscribe to newsletter']")).click();
		newsletterSubscription = myaccountPage.clickNewsletterLink();
		
		/* check Newsletter Subscription selected as NO */
		//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='0']")).isSelected());
		Assert.assertTrue(newsletterSubscription.IsNewsletterSubscriptionNO());
	}
	@Test(priority = 7)
	public void differentWaysOfNavigateRegisterAccountPage() throws IOException
	{
		//Check It is Register page or not
		Assert.assertTrue(registerPage.didWeNavigateToRegisterPage());
		
		// Click My Account --> Login	--> click Continue Button	
		headerOptions.clickMyAccountDropMenu(); //driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		accountLogin = headerOptions.clickLogin(); //driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
		accountLogin.clickContinueButton();	//driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();	
//		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Register']")).isDisplayed());
		Assert.assertTrue(registerPage.didWeNavigateToRegisterPage());
		
		// Click My Account --> Login	--> click Register Button from Right side column
		driver.navigate().to(prop.getProperty("AppURL"));
		headerOptions.clickMyAccountDropMenu();
		headerOptions.clickLogin();
		rightColumnOptions = new RightColumnOptions(driver);
		rightColumnOptions.clickRegister(); // driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Register']")).click();	
		//Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Register']")).isDisplayed());	
		Assert.assertTrue(registerPage.didWeNavigateToRegisterPage());
	}
	@Test(priority = 8)
	public void tryRegisterWithDifferentPassword()
	{	
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate());
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("12345");
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("P8PQa");
//		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
//		driver.findElement(By.xpath("//input[@name='agree']")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword("12345");
		registerPage.enterConfirmPassword("P8PQa");
		registerPage.selectNewsletterAsNO();
		registerPage.selectPrivacyPolicy();
		registerPage.clickContinueButton();
		
		
		String expectedWarningConfirmPassword = "Password confirmation does not match password!";
		//String actualWarningConfirmPassword = driver.findElement(By.xpath("//div[text() = 'Password confirmation does not match password!']")).getText();
		String actualWarningConfirmPassword = registerPage.getConfirmPasswordWarning();
		Assert.assertEquals(actualWarningConfirmPassword, expectedWarningConfirmPassword);	
	}
	@Test(priority = 9)
	public void RegisterWithExistingEmail()
	{		
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nirupam.majumdar@aot.edu.in");
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
//		driver.findElement(By.xpath("//input[@name='agree']")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail("nirupam.majumdar@aot.edu.in");
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectNewsletterAsNO();
		registerPage.selectPrivacyPolicy();
		registerPage.clickContinueButton();
		
		
		String expectedWarning = "Warning: E-Mail Address is already registered!";
		String actualWarning = registerPage.getPageLevelWarning();
	//	String actualWarning = driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		Assert.assertEquals(actualWarning, expectedWarning);
	}
	@Test(priority =10)
	public void tryRegisterWithWrongFormatingEmail() throws IOException, InterruptedException 
	{
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
//		driver.findElement(By.xpath("//input[@name='agree']")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		registerPage.enterFristName(prop.getProperty("fristName"));;
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectNewsletterAsNO();
		registerPage.selectPrivacyPolicy();
		registerPage.clickContinueButton();
		
		//send "nirupam.majumdar"
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(prop.getProperty("invalidEmailOne"));
		try {
			String expecteddWarringMessageOne= "Please include an '@' in the email address. 'nirupam.majumdar' is missing an '@'.";
			//String actualdWarringMessageOne = driver.findElement(By.xpath("//input[@id='input-email']")).getAttribute("validationMessage");
			String actualdWarringMessageOne = registerPage.getEmailValidationMessage();
			Assert.assertEquals(expecteddWarringMessageOne, actualdWarringMessageOne);
		}catch(Exception e) {
			String expecteddWarringMessageOne= "E-Mail Address does not appear to be valid!";
			//String actualdWarringMessageOne = driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
			String actualdWarringMessageOne = registerPage.getEmailWarning();
			Assert.assertEquals(expecteddWarringMessageOne, actualdWarringMessageOne);
		}
		
		
		Thread.sleep(4000);
		
		// send "nmajumdar@"		
		registerPage.clearEmailField(); //driver.findElement(By.xpath("//input[@id='input-email']")).clear();		
		registerPage.enterEmail(prop.getProperty("invalidEmailTwo")); //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(prop.getProperty("invalidEmailTwo"));
		String expecteddWarringMessageTwo= "E-Mail Address does not appear to be valid!";
		//String actualdWarringMessageTwo = driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
		String actualdWarringMessageTwo = registerPage.getEmailWarning();
		Assert.assertEquals(expecteddWarringMessageTwo, actualdWarringMessageTwo);
		
		Thread.sleep(4000);
		// send "nmajumdar@gmail"
		registerPage.clearEmailField(); //driver.findElement(By.xpath("//input[@id='input-email']")).clear();
		registerPage.enterEmail(prop.getProperty("invalidEmailThree")); //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(prop.getProperty("invalidEmailThree"));
		String expecteddWarringMessageThree= "E-Mail Address does not appear to be valid!";
		String actualdWarringMessageThree = registerPage.getEmailWarning(); //driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
		Assert.assertEquals(expecteddWarringMessageThree, actualdWarringMessageThree);
		
		Thread.sleep(4000);
		// send "nmajumdar@gmail."
		registerPage.clearEmailField(); //driver.findElement(By.xpath("//input[@id='input-email']")).clear();
		registerPage.enterEmail(prop.getProperty("invalidEmailFour")); //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(prop.getProperty("invalidEmailFour"));
		try {			
			String expecteddWarringMessageFour= "'.' is used at a wrong position in 'gmail.'.";
			String actualdWarringMessageFour = registerPage.getEmailValidationMessage(); //driver.findElement(By.xpath("//input[@id='input-email']")).getAttribute("validationMessage");
			Assert.assertEquals(expecteddWarringMessageFour, actualdWarringMessageFour);
		} catch(Exception e) {
			
			String expecteddWarringMessageFour= "E-Mail Address does not appear to be valid!";
			String actualdWarringMessageFour = registerPage.getEmailWarning(); //driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
			Assert.assertEquals(expecteddWarringMessageFour, actualdWarringMessageFour);
		}
				
		//System.out.println(actualdWarringMessageFour);
	}

	@Test(priority = 12)
	public void registerByKeboradKeys()
	{		
		//Actions action = new Actions(driver);
		action = getActions(driver);
		
//		for(int i=1;i<=23;i++) {
//			action.sendKeys(Keys.TAB).perform();
//		}
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,23);
		
		/* action.sendKeys("Nirupam")
				.sendKeys(Keys.TAB).sendKeys("Majumdar")
				.sendKeys(Keys.TAB).sendKeys(CommonUtils.randomEmailGenerate())
				.sendKeys(Keys.TAB).sendKeys("9623457216")
                .sendKeys(Keys.TAB).sendKeys("ntOV3NLHlcbld9Dy")
                .sendKeys(Keys.TAB).sendKeys("ntOV3NLHlcbld9Dy")
                .sendKeys(Keys.TAB).sendKeys(Keys.LEFT)
                .sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys(Keys.SPACE).pause(Duration.ofSeconds(5))
                .sendKeys(Keys.TAB).sendKeys(Keys.ENTER)
				.perform();
		*/
		action = typeTextUsingActions(action,"Nirupam");
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = typeTextUsingActions(action,"Majumdar");
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = typeTextUsingActions(action,CommonUtils.randomEmailGenerate());
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = typeTextUsingActions(action,"9623457216");
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = typeTextUsingActions(action,"ntOV3NLHlcbld9Dy");
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = typeTextUsingActions(action,"ntOV3NLHlcbld9Dy");
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.LEFT,1);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,2);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.SPACE,1);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.TAB,1);
		action = clickKeyBoardKeyMultiplaeTimes(action,Keys.ENTER,1);
		
		accountSuccess = new AccountSuccess(driver);
		Assert.assertTrue(accountSuccess.breacumSuccessIsDisplay());
		Assert.assertTrue(accountSuccess.logoutIsDisplay());
		
	}
	@Test(priority=13)
	public void placeholderCheck()
	{	
		//System.out.println(driver.findElement(By.xpath("//input[@id='input-firstname']")).getDomAttribute("placeholder"));
//		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-firstname']")).getDomAttribute("placeholder"), "First Name");
//		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-lastname']")).getDomAttribute("placeholder"), "Last Name");
//		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-email']")).getDomAttribute("placeholder"), "E-Mail");
//		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-telephone']")).getDomAttribute("placeholder"), "Telephone");
//		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-password']")).getDomAttribute("placeholder"), "Password");
//		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-confirm']")).getDomAttribute("placeholder"), "Password Confirm");	
		Assert.assertEquals(registerPage.getFirstNamePlaceholder(),"First Name");
		Assert.assertEquals(registerPage.getLastNamePlaceholder(),"Last Name");
		Assert.assertEquals(registerPage.getEmailPlaceholder(),"E-Mail");
		Assert.assertEquals(registerPage.getTelephonePlaceholder(),"Telephone");
		Assert.assertEquals(registerPage.getPasswordPlaceholder(), "Password");
		Assert.assertEquals(registerPage.getConfirmPasswordPlaceholder(),"Password Confirm");
	}
	@Test(priority = 14)
	public void verifyMandatoryFieldsSymbolAndColorInRegisterAccountPage() 
	{
		//WebElement FNelement = driver.findElement(By.xpath("//label[normalize-space()='First Name']"));
		WebElement FNelement = registerPage.getFristNameFieldLevelElement();
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		String color = (String) js.executeScript(
//		    "return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",
//		    element   // this is passed as arguments[0]
//		);
//		String content = (String) js.executeScript(
//			    "return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');",
//			    element   // this is passed as arguments[0]
//			);
		
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(FNelement,"color"));
		Assert.assertEquals("\"* \"", returnProperties(FNelement,"content"));
		
		WebElement LNelement = registerPage.getLastNameFieldLevelElement(); //driver.findElement(By.xpath("//label[normalize-space()='Last Name']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(LNelement,"color"));
		Assert.assertEquals("\"* \"", returnProperties(LNelement,"content"));
		
		WebElement Email_element = registerPage.getEmailFieldLevelElement(); //driver.findElement(By.xpath("//label[normalize-space()='E-Mail']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(Email_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(Email_element,"content"));
		
		WebElement Telephone_element = registerPage.getTelephoneFieldLevelElement(); //driver.findElement(By.xpath("//label[normalize-space()='Telephone']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(Telephone_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(Telephone_element,"content"));
		
		WebElement Password_element = registerPage.getPasswordFieldLevelElement();//driver.findElement(By.xpath("//label[normalize-space()='Password']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(Password_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(Password_element,"content"));
		
		WebElement CPassword_element = registerPage.getConfirmPasswordFieldLevelElement();//driver.findElement(By.xpath("//label[normalize-space()='Password Confirm']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(CPassword_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(CPassword_element,"content"));
	}
	public String returnProperties(WebElement element,String pseudoProperty)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return (String) js.executeScript(
			    "return window.getComputedStyle(arguments[0], '::before').getPropertyValue(arguments[1]);",
			    element,pseudoProperty   // this is passed as arguments[0]
			);
	}
	
	@Test(priority = 15)
	public void ResgisterUserStoreInDB() throws InterruptedException, IOException
	{
		String url = "jdbc:mysql://localhost:3307/opencart";
	    String username = "root";
	    String password = "";
	    prop = CommonUtils.loadProperties();  // load properties file
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://localhost/opencart/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		String fristInputName = prop.getProperty("fristName");
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(fristInputName);
		
		String lastInputName = prop.getProperty("lastName");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(lastInputName);
		
		String inputEmail = "wb.nirupam1998@gmail.com"; 
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(inputEmail);
		
		String inputPassword = prop.getProperty("password"); 
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(inputPassword);
		
		Actions action = new Actions(driver);
		action.sendKeys(Keys.TAB).sendKeys(Keys.SPACE).build().perform();
		action.sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys(Keys.SPACE).sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(10000);
		try {

	            Connection con = DriverManager.getConnection(url, username, password);
	
	            Statement stmt = con.createStatement();
	
	            ResultSet rs = stmt.executeQuery(
	                "SELECT firstname, lastname, email FROM oc_customer");
	
	            while (rs.next()) {
	
	                System.out.println("First Name : " + rs.getString("firstname"));
	                System.out.println("Last Name  : " + rs.getString("lastname"));
	                System.out.println("Email Name  : " + rs.getString("email"));
	                
	                Assert.assertEquals(rs.getString("firstname"), fristInputName);
	                Assert.assertEquals(rs.getString("lastname"), lastInputName);
	                Assert.assertEquals(rs.getString("email"), inputPassword);
	            }
	
	            rs.close();
	            stmt.close();
	            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	@Test(priority = 16)
	public void registerMandatoryFieldsOnlySpace()
	{
//		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(" ");
//		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(" ");
//		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(" "); // Email
//		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(" ");
//		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(" ");
//		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(" ");
//		 driver.findElement(By.xpath("//input[@name='agree']")).click();
//		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 registerPage.enterFristName(" ");
		 registerPage.enterLastName(" ");
		 registerPage.enterEmail(" ");
		 registerPage.enterTelephone(" ");
		 registerPage.enterPassword(" ");
		 registerPage.enterConfirmPassword(" ");
		 registerPage.selectPrivacyPolicy();
		 registerPage.clickContinueButton();
		 String FNameExpectedWarring = "First Name must be between 1 and 32 characters!";
		 String lastNameExpectedWarring = "Last Name must be between 1 and 32 characters!";
		 String emailExpectedWarring = "E-Mail Address does not appear to be valid!";
		 String telePhoneExpectedWarring = "Telephone must be between 3 and 32 characters!";
		 String passwordExpectedWarring = "Password must be between 4 and 20 characters!";
		 
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]")).getText(), FNameExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")).getText(), lastNameExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText(), emailExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")).getText(), telePhoneExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Password must be between 4 and 20 characters!')]")).getText(), passwordExpectedWarring);
	}
	@Test(priority = 17, dataProvider = "passwords")
	public void registerAccountCheckPasswordComplexityStander(String password)
	{	 
//		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); // Email
//		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
//		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(password);
//		 driver.findElement(By.xpath("//input[@name='agree']")).click();
//		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(password);
		registerPage.enterConfirmPassword(password);
		registerPage.selectPrivacyPolicy();
		registerPage.clickContinueButton();
		 
		 //Assert.assertFalse(driver.findElement(By.xpath("//a[normalize-space()='Success']")).isDisplayed());
		 String expectedwarnning = "Password must have complexity stander"; //Guess value
		 boolean b = false;
		 try {
			 	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			 	WebElement warning = wait.until(ExpectedConditions.visibilityOfElementLocated(
				     By.xpath("//input[@id='input-password']/following-sibling::div")
				 ));
				String actualwarnning =warning.getText();
				if( actualwarnning.equals(expectedwarnning))
				{
					b = true;
				}
				
			} catch (TimeoutException e) {
				b = false;
			}
			Assert.assertTrue(b);
	}
	@DataProvider(name = "passwords")
	public Object[] getpassword()
	{
		return new Object[] {
				"12345",
				"abcdefg",
				"123xyz",
				"AB1245",
				
		};
	}
	@Test(priority = 18)
	public void RF_FieldHightWidthCheck() 
	{

		// ========================First Name validation===========================================
		//WebElement firstName = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		WebElement firstName = registerPage.getFirstName();
		String expectedHeight = "34px";
		String expectedWidth = "701.25px";
		Assert.assertEquals(registerPage.getFirstNameCSSProperty("height"), expectedHeight);
		Assert.assertEquals(registerPage.getFirstNameCSSProperty("width"), expectedWidth);

		// Nothing pass
		firstName.sendKeys("");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		String expectedWarnning = "First Name must be between 1 and 32 characters!";
		Assert.assertEquals(
				CommonUtils.getValidationMessage(driver,
						"//div[contains(text(),'First Name must be between 1 and 32 characters!')]").getText(),
				expectedWarnning);

		// Single char pass
		firstName = registerPage.getFirstName(); //driver.findElement(By.xpath("//input[@id='input-firstname']"));
		registerPage.clearFirstname();
		registerPage.enterFristName("a"); //firstName.sendKeys("a");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			// Assert.assertFalse(driver.findElement(By.xpath("//div[contains(text(),'First
			// Name must be between 1 and 32 characters!')]")).isDisplayed());
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
							.isDisplayed(),
					expectedWarnning);
		} catch (Exception e) {
			Assert.assertTrue(true);
		}

		// 16 char pass
		firstName = registerPage.getFirstName(); //driver.findElement(By.xpath("//input[@id='input-firstname']"));
		registerPage.clearFirstname();//firstName.clear();
		registerPage.enterFristName("aaaabbbbccccdddd");//firstName.sendKeys("aaaabbbbccccdddd");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}

		// 32 char pass
		firstName = registerPage.getFirstName(); //driver.findElement(By.xpath("//input[@id='input-firstname']"));
		registerPage.clearFirstname(); //firstName.clear();
		registerPage.enterFristName("aaaabbbbccccddddaaaabbbbccccdddd");//firstName.sendKeys("aaaabbbbccccddddaaaabbbbccccdddd");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		// 33 char pass
		firstName = registerPage.getFirstName(); //driver.findElement(By.xpath("//input[@id='input-firstname']"));
		registerPage.clearFirstname(); //firstName.clear();
		registerPage.enterFristName("aaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccdddde"); //firstName.sendKeys("aaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccdddde");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
						.isDisplayed());
		// ========================Last Name validation===========================================
		
		expectedHeight = "34px";
		expectedWidth = "701.25px";
		Assert.assertEquals(registerPage.getLastNameCSSProperty("height"), expectedHeight); //Assert.assertEquals(lasttName.getCssValue("height"), expectedHeight);
		Assert.assertEquals(registerPage.getLastNameCSSProperty("width"), expectedWidth);

		// Nothing pass
		registerPage.enterLastName(""); //lasttName.sendKeys("");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		expectedWarnning = "Last Name must be between 1 and 32 characters!";
		Assert.assertEquals(
				CommonUtils.getValidationMessage(driver,
						"//div[contains(text(),'Last Name must be between 1 and 32 characters!')]").getText(),
				expectedWarnning);

		registerPage.clearLastname(); //lasttName.clear();
		registerPage.enterLastName("a");  //lasttName.sendKeys("a");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}

		registerPage.clearLastname();  //lasttName.clear();
		registerPage.enterLastName("aaaabbbbccccdddd");   //lasttName.sendKeys("aaaabbbbccccdddd");
		registerPage.clickContinueButton();  //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}

		registerPage.clearLastname();  //lasttName.clear();
		registerPage.enterLastName("aaaabbbbccccddddaaaabbbbccccdddd"); //lasttName.sendKeys("aaaabbbbccccddddaaaabbbbccccdddd");
		registerPage.clickContinueButton();  //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		registerPage.clearLastname();  //lasttName.clear();
		registerPage.enterLastName("aaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccdddde"); //lasttName.sendKeys("aaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccdddde");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
						.isDisplayed());
		// ========================Telephone Name validation=========================================== //
		
		registerPage.getTelephone();
		expectedHeight = "34px";
		expectedWidth = "701.25px";
		Assert.assertEquals(registerPage.getTelephoneCSSProperty("height"), expectedHeight); //Assert.assertEquals(telephone.getCssValue("height"), expectedHeight);
		Assert.assertEquals(registerPage.getTelephoneCSSProperty("width"), expectedWidth); //Assert.assertEquals(telephone.getCssValue("width"), expectedWidth);

		// Nothing pass
		registerPage.enterTelephone(""); //telephone.sendKeys("");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		expectedWarnning = "Telephone must be between 3 and 32 characters!";
		Assert.assertEquals(
				CommonUtils.getValidationMessage(driver,
						"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]").getText(),
				expectedWarnning);

		registerPage.getTelephone();
		registerPage.clearTelephone(); //telephone.clear();
		registerPage.enterTelephone("1");  //telephone.sendKeys("1");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
						.isDisplayed());

		registerPage.getTelephone();
		registerPage.clearTelephone(); //telephone.clear();
		registerPage.enterTelephone("12"); //telephone.sendKeys("12");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
						.isDisplayed());

		registerPage.getTelephone();
		registerPage.clearTelephone(); //telephone.clear();
		registerPage.enterTelephone("125"); //telephone.sendKeys("125");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		registerPage.getTelephone();
		registerPage.clearTelephone();  //telephone.clear();
		registerPage.enterTelephone("1234123412341234");  //telephone.sendKeys("1234123412341234");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}

		registerPage.getTelephone();
		registerPage.clearTelephone(); //telephone.clear();
		registerPage.enterTelephone("12341234123412341234123412341234"); //telephone.sendKeys("12341234123412341234123412341234");
		registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		registerPage.getTelephone();
		registerPage.clearTelephone(); //telephone.clear();
		registerPage.enterTelephone("123412341234123412341234123412333"); //telephone.sendKeys("123412341234123412341234123412333");
		registerPage.clickContinueButton();   //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
						.isDisplayed());
	}
	@Test(priority = 19)
	public void RegisterWithLeadingTelling() 
	{		
		 String enterFirstname = "     "+prop.getProperty("fristName")+"    ";
		 String enterLastname = "    "+ prop.getProperty("lastName")+"   ";
		 String enterTelephone = "   " +prop.getProperty("telephone")+"   ";
		 String enterEmail = "   "+ CommonUtils.randomEmailGenerate() + "   ";	 
		 registerPage.enterFristName(enterFirstname);	//driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(enterFirstname);
		 registerPage.enterLastName(enterLastname);    //driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(enterLastname);
		 registerPage.enterEmail(enterEmail);  //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(enterEmail); // Email
		 registerPage.enterTelephone(enterTelephone);  //driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(enterTelephone);
		 registerPage.enterPassword(prop.getProperty("password"));	//driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
		 registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));	//driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
		 registerPage.selectPrivacyPolicy();	//driver.findElement(By.xpath("//input[@name='agree']")).click();
		 accountSuccess = registerPage.clickContinueButton();	//driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 myaccountPage = accountSuccess.clickContinue();	//driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		 myAccountInformationPage = myaccountPage.clickEditYourAccountInformationLink(); //driver.findElement(By.xpath("//a[normalize-space()='Edit your account information']")).click();
		 
		 if(myAccountInformationPage.myAccountInformationHeadingIsDisplay())	//By.xpath("//h1[normalize-space()='My Account Information']")).isDisplayed()
		 {
			 WebElement fname = myAccountInformationPage.getFirstName(); //driver.findElement(By.xpath("//input[@id='input-firstname']"));
			 WebElement lname = myAccountInformationPage.getLastName();	// driver.findElement(By.xpath("//input[@id='input-lastname']"));
			 WebElement email = myAccountInformationPage.getEmail(); //driver.findElement(By.xpath("//input[@id='input-email']"));
			 WebElement telephone = myAccountInformationPage.getTelephone(); //driver.findElement(By.xpath("//input[@id='input-telephone']"));
			 
			 SoftAssert softAssert = new SoftAssert();
			 softAssert.assertEquals(fname.getDomAttribute("value"),enterFirstname.trim());
			 softAssert.assertEquals(lname.getDomAttribute("value"), enterLastname.trim());
			 softAssert.assertEquals(telephone.getDomAttribute("value"),enterTelephone.trim());
			 softAssert.assertEquals(email.getDomAttribute("value"), enterEmail.trim());
			 softAssert.assertAll();
		 }
	}
	@Test(priority = 20)
	public void privacyCheckBoxNotSelectedByDefault()
	{
		
		//WebElement privacyCheckBox =  driver.findElement(By.xpath("//input[@name='agree']"));
		
		Assert.assertFalse(registerPage.PrivacyPolicyIsSelected());
		
	}
	@Test(priority = 21)
	public void privacyCheckBoxNotSelectedByDefault2()
	{
		// WebElement privacyCheckBox = driver.findElement(By.xpath("//input[@name='agree']"));
//		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); // Email
//		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();
//		
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.clickContinueButton();

		String ExpectedWarningMessage = "Warning: You must agree to the Privacy Policy!";

		Assert.assertEquals(registerPage.getPageLevelWarning(),
				/*
				 * driver.findElement(By.
				 * xpath("//div[@class='alert alert-danger alert-dismissible']")).getText(),
				 */
				ExpectedWarningMessage);
	}
	@Test(priority = 22)
	public void checkPriorityHiddenMode()
	{
//		WebElement password =	driver.findElement(By.xpath("//input[@id='input-password']"));
//		WebElement confirmPassword = driver.findElement(By.xpath("//input[@id='input-confirm']"));
		
		//Assert.assertEquals(password.getDomAttribute("type"),"password");
//		Assert.assertEquals(confirmPassword.getDomAttribute("type"),"password");
		
		Assert.assertEquals(registerPage.getPassswordDOMAttribute("type") , "password");
		Assert.assertEquals(registerPage.getConfirmPassswordDOMAttribute("type"), "password");
		
	}
	@Test(priority = 23)
	public  void clickLinksOnRegisterPage() throws InterruptedException
	{
		contactUs = headerOptions.clickPhoneIcon();  //driver.findElement(By.xpath("//i[@class='fa fa-phone']")).click(); //Click Phone sign in header
		Assert.assertTrue(contactUs.headingContactUsIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Contact Us']")).isDisplayed());
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		
		//footerPage = new FooterPage(driver); 
		footerPage = registerPage.getFooterPage(); /*  RegisterPage object is created in BeforeMethod. RegisterPage is a subclass of RootPage  */
		contactUs = footerPage.clickContactUs();  //driver.findElement(By.xpath("//a[normalize-space()='Contact Us']")).click(); // click Contact Us in footer
		//Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Contact Us']")).isDisplayed());
		Assert.assertTrue(contactUs.headingContactUsIsDisplay());
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//b[normalize-space()='Privacy Policy']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='×']")));
		element.click();
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		accountLogin = headerOptions.clickHeartIcon(); //driver.findElement(By.xpath("//i[@class='fa fa-heart']")).click(); //heart sign in header
		//Assert.assertTrue(driver.findElement(By.xpath("//div[@id='account-login']//li[3]")).isDisplayed()); //login page validation
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		searchPage = headerOptions.clickSearchButton(); //driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();  // Click search button
		Assert.assertEquals(getTitle(driver), "Search"); //Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Search']")).isDisplayed());  //Search page  validation
		driver.navigate().to("https://tutorialsninja.com/demo/index.php?route=account/register");
		
		//driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Login']")).click();
	    //wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='list-group-item'][normalize-space()='Login']"))).click();		
		rightColumnOptions = registerPage.getRightColumnOptions(); //rightColumnOptions = new RightColumnOptions(driver);
		accountLogin = rightColumnOptions.Clicklogin();
		//Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());  //login page validation
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		
		forgotYourPasswordPage = rightColumnOptions.clickForgotPassowrdLink(); //driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Forgotten Password']")).click(); //Click Forgot Password Button
		Assert.assertEquals(getTitle(driver), "Forgot Your Password?"); // Forgot Password page title validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		//driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='My Account']")).click();
		accountLogin = rightColumnOptions.clickMyAccount();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());  //login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		
		//driver.findElement(By.xpath("//a[normalize-space()='Address Book']")).click(); // click address book
		accountLogin = rightColumnOptions.clickAddressBook();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		//driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Wish List']")).click();
		accountLogin = rightColumnOptions.clickWishListLink();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay());  // Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		//driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Order History']")).click(); // click order history
		accountLogin = rightColumnOptions.clickOrderHistoryLink();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		//driver.findElement(By.xpath("//a[normalize-space()='Downloads']")).click(); // click download
		accountLogin = rightColumnOptions.clickDownloadLink();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		accountLogin = rightColumnOptions.clickRecurringPaymentsLink(); //driver.findElement(By.xpath("//a[normalize-space()='Recurring payments']")).click(); // Click recurring button
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
		
		
		accountLogin = rightColumnOptions.clickRewardPointsLink();//driver.findElement(By.xpath("//a[normalize-space()='Reward Points']")).click(); // Click Reward point
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
						
		accountLogin = rightColumnOptions.clickReturnsLink(); //driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Returns']")).click();
		Assert.assertTrue(accountLogin.loginBreadcumIsDisplay()); //Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		navigateBackToPreviousPage(driver); //driver.navigate().back();
	}
	
	@Test(priority = 24)
	public void tryToRegisterWithDifferentPassword()
	{		 
		 registerPage.enterFristName(prop.getProperty("fristName"));//driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
		 registerPage.enterLastName(prop.getProperty("lastName"));	//driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
		 registerPage.enterEmail(CommonUtils.randomEmailGenerate());	//driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); // Email
		 registerPage.enterTelephone(prop.getProperty("telephone"));	//driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
		 registerPage.enterPassword("1897345976");	//driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("1897345976");
		 registerPage.enterConfirmPassword("12345");	//driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("12345"); // Provide different Password
		 registerPage.selectPrivacyPolicy();	//driver.findElement(By.xpath("//input[@name='agree']")).click();
		 registerPage.clickContinueButton(); //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		 String expectedWarningConfirmPassword = "Password confirmation does not match password!";
		 String actualdWarningConfirmPassword = registerPage.getConfirmPasswordWarning(); 
		 //driver.findElement(By.xpath("//div[contains(text(),'Password confirmation does not match password!')]")).getText();
		 Assert.assertEquals(actualdWarningConfirmPassword, expectedWarningConfirmPassword);
	}
	@Test(priority = 25)
	public void MisliniousCheckInRegisterAccountPage()
	{
		
		 //Check URL
		 String expectedURL = prop.getProperty("RegisterURL");
		 Assert.assertEquals(getCurrentURL(driver),expectedURL);
		 // Check Title
		 String expectedTitle = "Register Account";
		 Assert.assertEquals(getTitle(driver) , expectedTitle);
		 
		 String pageHeading = "Register Account";
		// Assert.assertEquals(driver.findElement(By.xpath("//h1[normalize-space()='Register Account']")).getText(), pageHeading);
		 Assert.assertEquals(registerPage.getHeading(), pageHeading);
		 
		 String breadcrumb = "Register";
		 //Assert.assertEquals(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Register']")).getText(), breadcrumb);
		 Assert.assertEquals(registerPage.getBreadcrumb(), breadcrumb);
	}
	@Test(priority = 27)
	public void registerWithDifferentEnvironment()
	{
//		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(prop.getProperty("fristName"));
//		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(prop.getProperty("lastName"));
//		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); // Email
//		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(prop.getProperty("telephone"));
//		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("password"));
//		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("confirmPassword"));
//		 driver.findElement(By.xpath("//input[@name='agree']")).click();
//		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		registerPage.enterFristName(prop.getProperty("fristName"));	
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterEmail(CommonUtils.randomEmailGenerate());
		registerPage.enterPassword(prop.getProperty("password"));
		registerPage.enterConfirmPassword(prop.getProperty("confirmPassword"));
		registerPage.selectPrivacyPolicy();
		accountSuccess = registerPage.clickContinueButton();
		
		// Assert.assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Success']")).isDisplayed());
		Assert.assertTrue(accountSuccess.breacumSuccessIsDisplay()); 
	}
	
}
