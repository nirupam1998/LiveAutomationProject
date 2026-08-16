package tutorialsninja.register;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;

public class TC_RF_006
{
	WebDriver driver;
	@Test
	public void registerWithNewsletterFieldYes()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Parag");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Saxena");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate());
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("8791256427");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("vUK92K@ZEP8PQa");
		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("vUK92K@ZEP8PQa");
		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		//Assert.assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Success']")).isDisplayed());
		driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		
		driver.findElement(By.xpath("//a[normalize-space()='Subscribe / unsubscribe to newsletter']")).click();
		//System.out.println(driver.findElement(By.xpath("//input[@name=\"newsletter\"][@value=\"1\"]")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='0']")).isSelected());
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
