package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TC_RF_013 
{
	WebDriver driver;
	@Test
	public void placeholderCheck()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		//System.out.println(driver.findElement(By.xpath("//input[@id='input-firstname']")).getDomAttribute("placeholder"));
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-firstname']")).getDomAttribute("placeholder"), "First Name");
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-lastname']")).getDomAttribute("placeholder"), "Last Name");
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-email']")).getDomAttribute("placeholder"), "E-Mail");
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-telephone']")).getDomAttribute("placeholder"), "Telephone");
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-password']")).getDomAttribute("placeholder"), "Password");
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-confirm']")).getDomAttribute("placeholder"), "Password Confirm");
		
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
