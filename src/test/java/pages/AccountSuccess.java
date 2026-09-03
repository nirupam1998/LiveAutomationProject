package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class AccountSuccess extends RootPage
{
	//WebDriver driver;

	public AccountSuccess(WebDriver driver) {
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	private WebElement logoutOption;
	
	@FindBy(xpath = "//a[normalize-space()='Success']")
	private WebElement successOption;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	private WebElement heading;
	
	@FindBy(xpath = "//div[@id='content']/p")
	private List<WebElement> allMessages;
	
	@FindBy(xpath="//a[normalize-space()='Continue']") private WebElement continueButton;
	
	public boolean logoutIsDisplay() {
		return logoutOption.isDisplayed();
	}

	public boolean breacumSuccessIsDisplay() {
		return successOption.isDisplayed();
	}
	
	public String getHeading()
	{
		return heading.getText();
	}
	
	public  List<WebElement> listOfMessages()
	{
		return allMessages;
	}
	
	public MyAccountPage clickContinue()
	{
		continueButton.click();
		//return new MyAccountPage(driver);
		return new MyAccountPage(getDriver());
	}
}
