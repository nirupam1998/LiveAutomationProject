package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TC_RF_014 
{
	WebDriver driver;
	@Test
	public void verifyMandatoryFieldsSymbolAndColorInRegisterAccountPage() 
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		WebElement FNelement = driver.findElement(By.xpath("//label[normalize-space()='First Name']"));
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
		
		WebElement LNelement = driver.findElement(By.xpath("//label[normalize-space()='Last Name']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(LNelement,"color"));
		Assert.assertEquals("\"* \"", returnProperties(LNelement,"content"));
		
		WebElement Email_element = driver.findElement(By.xpath("//label[normalize-space()='E-Mail']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(Email_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(Email_element,"content"));
		
		WebElement Telephone_element = driver.findElement(By.xpath("//label[normalize-space()='Telephone']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(Telephone_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(Telephone_element,"content"));
		
		WebElement Password_element = driver.findElement(By.xpath("//label[normalize-space()='Password']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(Password_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(Password_element,"content"));
		
		WebElement CPassword_element = driver.findElement(By.xpath("//label[normalize-space()='Password Confirm']"));
		Assert.assertEquals("rgb(255, 0, 0)", returnProperties(CPassword_element,"color"));
		Assert.assertEquals("\"* \"", returnProperties(CPassword_element,"content"));
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
	public String returnProperties(WebElement element,String pseudoProperty)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return (String) js.executeScript(
			    "return window.getComputedStyle(arguments[0], '::before').getPropertyValue(arguments[1]);",
			    element,pseudoProperty   // this is passed as arguments[0]
			);
	}
}
