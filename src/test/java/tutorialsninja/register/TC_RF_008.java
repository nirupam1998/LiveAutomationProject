package tutorialsninja.register;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;

public class TC_RF_008 
{
	WebDriver driver;
	@Test
	public void tryRegisterWithDifferentPassword()
	{
		driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Parag");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Saxena");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate());
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("8791256427");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("12345");
		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		String expectedWarningConfirmPassword = "Password confirmation does not match password!";
		String actualWarningConfirmPassword = driver.findElement(By.xpath("//div[text() = 'Password confirmation does not match password!']")).getText();
		Assert.assertEquals(actualWarningConfirmPassword, expectedWarningConfirmPassword);
	
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
