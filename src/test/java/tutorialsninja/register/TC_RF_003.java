package tutorialsninja.register;


import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;

public class TC_RF_003 
{
	WebDriver driver;
	@Test
	public void registerWithAllFields()
	{
		 driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Rana");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Datta");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); //Email
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("7985941687");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("fxKVfJwlB49CPF67");
		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("fxKVfJwlB49CPF67");
		driver.findElement(By.xpath("//label[normalize-space()='Yes']")).click();
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();	
		
		//ER-1
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed()); // check logout button
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Success']")).isDisplayed()); //check Success button
		String expectedHeading = "Your Account Has Been Created!";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']")).getText(),expectedHeading); //Heading
		//ER-2
		driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Edit your account information']")).isDisplayed()); //Edit your account information --> link Display
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
	
}
