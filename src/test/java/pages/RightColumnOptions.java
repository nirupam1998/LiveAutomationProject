package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.root.RootPage;

public class RightColumnOptions extends RootPage{
	//WebDriver driver;
	WebDriverWait wait;
	
	public RightColumnOptions(WebDriver driver)
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Register']") WebElement register;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Login']") WebElement login;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Forgotten Password']") private WebElement forgotPassowrdLink;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='My Account']") private WebElement MyAccountLink;
	@FindBy(xpath = "//a[normalize-space()='Address Book']") private WebElement addressBook;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Wish List']") private WebElement wishListLink;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Order History']") private WebElement orderHistoryLink;
	@FindBy(xpath = "//a[normalize-space()='Downloads']") private WebElement downloadLink;
	@FindBy(xpath = "//a[normalize-space()='Recurring payments']") private WebElement recurringPaymentsLink;
	@FindBy(xpath = "//a[normalize-space()='Reward Points']") private WebElement rewardPointsLink;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Returns']")  private WebElement returnsLink;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")  private WebElement logOutLink;
	
	public boolean isLogoutDisplay() {
		return elementsUtilities.elelemtIsDisplayed(logOutLink);
	}
	public AccountLogOut clickLogOutLink()
	{
		elementsUtilities.clickElement(logOutLink);
		return new AccountLogOut(driver);
	}
	public AccountLogin clickReturnsLink() {
		//returnsLink.click();
		elementsUtilities.clickElement(returnsLink);
		return new AccountLogin(driver);
	}
	
	public AccountLogin clickRewardPointsLink() {
		//rewardPointsLink.click();
		elementsUtilities.clickElement(rewardPointsLink);
		return new AccountLogin(driver);
	}
	public AccountLogin clickRecurringPaymentsLink() {
		elementsUtilities.clickElement(recurringPaymentsLink); //recurringPaymentsLink.click();
		return new AccountLogin(driver);
	}
	
	public AccountLogin clickDownloadLink() {
		elementsUtilities.clickElement(downloadLink);  //downloadLink.click();
		return new AccountLogin(driver);
	}
	public AccountLogin clickOrderHistoryLink() {
		elementsUtilities.clickElement(orderHistoryLink);    //orderHistoryLink.click();
		return new AccountLogin(driver);
	}
	public AccountLogin clickWishListLink() {
		elementsUtilities.clickElement(wishListLink);   //wishListLink.click();
		return new AccountLogin(driver);
	}
	
	public AccountLogin clickAddressBook() {
		elementsUtilities.clickElement(addressBook);   //addressBook.click();
		return new AccountLogin(driver);
	}

	public AccountLogin clickMyAccount() {
		elementsUtilities.clickElement(MyAccountLink);    //MyAccountLink.click();
		return new AccountLogin(driver);
	}

	public ForgotYourPasswordPage clickForgotPassowrdLink() {
		elementsUtilities.clickElement(forgotPassowrdLink);   //forgotPassowrdLink.click();
		return new ForgotYourPasswordPage(driver);
	}

	public RegisterPage clickRegister() {
		elementsUtilities.clickElement(register);   //register.click();
		return new RegisterPage(getDriver());
	}

	public AccountLogin Clicklogin() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//a[@class='list-group-item'][normalize-space()='Login']"))).click();
		return new AccountLogin(driver);
	}
}
