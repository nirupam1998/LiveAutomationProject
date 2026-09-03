package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pages.root.RootPage;

public class RightColumnOptions extends RootPage{
	//WebDriver driver;
	public RightColumnOptions(WebDriver driver)
	{
		super(driver);
//		this.driver = driver;
//		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Register']") WebElement register;
	public RegisterPage clickRegister()
	{
		register.click();
		return new RegisterPage(getDriver());
	}
}
