package Utils;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonUtils 
{
	public static String randomEmailGenerate()
	{
		Date date = new Date();
		return date.toString().replaceAll("\\s","").replaceAll("\\:","") + "@gmail.com";
	}
	// element not loaded properly by the time
	public static WebElement getValidationMessage(WebDriver driver, String xpathExpression) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement element = wait.until(
	        ExpectedConditions.refreshed(
	            ExpectedConditions.visibilityOfElementLocated(By.xpath(xpathExpression))
	        )
	    );
	    return element;
	}

}
