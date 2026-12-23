package pages.root;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.ElementsUtilities;
import pages.FooterPage;
import pages.HeaderOptions;
import pages.RightColumnOptions;

public class RootPage {
	protected WebDriver driver;
	public ElementsUtilities elementsUtilities;
	public Properties prop;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") private WebElement pageLvevelWarning;
	
	public RootPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		elementsUtilities = new ElementsUtilities(driver);
	}
	
	

	public WebDriver getDriver() {
		return driver;
	}
	
	public FooterPage getFooterPage()
	{
		return new FooterPage(driver);
	}
	public HeaderOptions getHeaderOptions() {
		return new HeaderOptions(driver);
	}
	public RightColumnOptions getRightColumnOptions()
	{
		return new RightColumnOptions(driver);
	}
	public String getPageLevelWarning() {
		//return pageLvevelWarning.getText();
		return elementsUtilities.getElementText(pageLvevelWarning);
	}
}
