package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HeaderOptions 
{
	WebDriver driver;
	public HeaderOptions(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']") private WebElement  myAccountDropDownMenu;
	@FindBy(xpath = "//a[normalize-space()='Register']") private WebElement registerOption;
	public void clickMyAccountDropMenu()
	{
		myAccountDropDownMenu.click();
	}
	public RegisterPage clickRegisterOption()
	{
		registerOption.click();
		return new RegisterPage(driver);
	}
}
