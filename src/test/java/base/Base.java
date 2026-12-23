package base;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import Utils.CommonUtils;
import pages.AccountLogOut;
import pages.AccountLogin;
import pages.AccountSuccess;
import pages.ChangePassword;
import pages.ContactUs;
import pages.FooterPage;
import pages.ForgotYourPasswordPage;
import pages.HeaderOptions;
import pages.HomeYourStorePage;
import pages.MyAccountInformationPage;
import pages.MyAccountPage;
import pages.NewsletterSubscription;
import pages.RegisterPage;
import pages.RightColumnOptions;
import pages.SearchPage;
import pages.ShoppingCartPage;

public class Base {
	
	public Properties prop;
	public RegisterPage registerPage;
	public MyAccountPage myAccountPage;
	public String browser;
	public HeaderOptions headerOptions;
	public AccountSuccess accountSuccess;
	public MyAccountPage myaccountPage;
	public AccountLogin accountLogin;
	public NewsletterSubscription newsletterSubscription;
	public RightColumnOptions rightColumnOptions;
	public MyAccountInformationPage myAccountInformationPage;
	public ContactUs contactUs;
	public FooterPage footerPage;
	public SearchPage searchPage;
	public ForgotYourPasswordPage forgotYourPasswordPage;
	public ChangePassword changePassword;
	public AccountLogOut accountLogOut;
	public HomeYourStorePage homeYourStorePage;
	WebDriver driver;
	public Actions action;
//	public LogOut logout;
	public ShoppingCartPage shoppingCartPage;
	public WebDriver openBrowserAndApplicationURL() throws IOException
	{
		
		prop = CommonUtils.loadProperties();  // load properties file
		browser = prop.getProperty("browserName"); // Fetch browser name from properties file
		
		switch(browser.toLowerCase())
		 {
		 	case "chrome": 
		 		driver = new ChromeDriver();
		 		break;
		 	case "firefox":
		 		driver = new FirefoxDriver();
		 		break;
		 	case "edge":
		 		driver = new EdgeDriver();
		 		break;
		 }
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.get(prop.getProperty("AppURL")); //Fetch from property file
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
	}
	public void closedBrowser(WebDriver driver)
	{
		if (driver != null) {
	        try {
	            driver.quit();
	        } catch (NoSuchSessionException e) {
	            System.out.println("Session already closed.");
	        }
	    }
	}
	public String getTitle(WebDriver driver) {
		return driver.getTitle();
	}
	public String getCurrentURL(WebDriver driver) {
		return driver.getCurrentUrl();
	}
	
	public void navigateBackToPreviousPage(WebDriver driver)
	{
		driver.navigate().back();
	}
	public void browserRefresh(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	//**** Key Board Actions Functionality ****//
	public Actions getActions(WebDriver driver)
	{
		Actions actions = new Actions(driver);
		return actions;
	}
	public Actions clickKeyBoardKeyMultiplaeTimes(Actions actions,Keys key,int noOfTimes) {
		for(int i=1;i<=noOfTimes;i++) {
			action.sendKeys(key).perform();
		}
		
		return actions;
	}
	public Actions typeTextUsingActions(Actions actions,String text)
	{
		action.sendKeys(text).perform();
		return actions;
		
	}
	//**** Key Board Actions Functionality ****//
	
	// get page Source
	public String getPageSourceCode() {
		return driver.getPageSource();
	}
	
	//Register new user
	public String[] getCredentialsUsingNewRegistation() throws IOException
	{
		String email = CommonUtils.randomEmailGenerate();
		String password = prop.getProperty("password");
		
	    
		driver = openBrowserAndApplicationURL();

		headerOptions = new HeaderOptions(driver);
		headerOptions.clickMyAccountDropMenu();   
		registerPage = headerOptions.clickRegisterOption();
		registerPage.enterFristName(prop.getProperty("fristName"));
		registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(email);
		registerPage.enterTelephone(prop.getProperty("telephone"));
		registerPage.enterPassword(password);
		registerPage.enterConfirmPassword(password);
		registerPage.selectPrivacyPolicy();
		registerPage.clickContinueButton();
		driver.close();
		return new String[] {email, password};
	}
}
