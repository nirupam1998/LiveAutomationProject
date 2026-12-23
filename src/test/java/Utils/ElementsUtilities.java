package Utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ElementsUtilities {
	WebDriver driver;
	public ElementsUtilities(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public void clickElement(WebElement element) {
		if(elelemtIsDisplayed(element) && element.isEnabled()) {
			element.click();
		}
	}
	public void copyingTeaxtUsingKeboardKey() {
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
		.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).build().perform();
	}
	public void pasteTextUsingKeboardAction()
	{
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();
	}
	public String getElementDomAttribute(WebElement element, String domName)
	{
		return element.getDomAttribute(domName);
	}
	public boolean elelemtIsDisplayed(WebElement element)
	{
		boolean b=false;
		try	{
			b = element.isDisplayed();
		} catch(Exception e) {
			b = false;
		}
		return b;
	}
	
	public boolean elementIsSelected(WebElement element)
	{
		boolean b=false;
		if(elelemtIsDisplayed(element)) {
			b = element.isSelected();
		}
		return b;
	}
	
	public String getCSSPropertyValues(WebElement element,String proprtyName)
	{
		return element.getCssValue(proprtyName);
	}
	public void clearTextFroElement(WebElement element)
	{
		if(elelemtIsDisplayed(element) && element.isEnabled()) {
			element.clear();
		}
	}

	public String getElementText(WebElement element) {
		return element.getText();
	}
	// Set string in input box
	public void sendElementKeys(WebElement element,String item)
	{
		if(elelemtIsDisplayed(element) && element.isEnabled()) {
			element.clear();
			element.sendKeys(item);
		}
	}
}
