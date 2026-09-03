package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;

import pages.root.RootPage;

public class HeaderOptions extends RootPage
{
	//WebDriver driver;
	public HeaderOptions(WebDriver driver) 
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']") private WebElement  myAccountDropDownMenu;
	@FindBy(xpath = "//a[normalize-space()='Register']") private WebElement registerOption;
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']") private WebElement login;
	
	public void clickMyAccountDropMenu()
	{
		myAccountDropDownMenu.click();
	}
	public RegisterPage clickRegisterOption()
	{
		registerOption.click();
		//return new RegisterPage(driver);
		return new RegisterPage(getDriver());
	}
	
	public AccountLogin clickLogin()
	{
		login.click();
		//return new AccountLogin(driver);
		return new AccountLogin(getDriver());
	}
}
