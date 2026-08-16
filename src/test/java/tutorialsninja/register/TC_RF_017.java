package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utils.CommonUtils;

public class TC_RF_017 
{
	WebDriver driver;
	@Test(dataProvider = "passwords")
	public void registerAccountCheckPasswordComplexityStander(String password)
	{
		driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://tutorialsninja.com/demo/");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.findElement(By.xpath("//a[@title='My Account']")).click();
		 driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		 
		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Nirupam");
		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Majumdar");
		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(CommonUtils.randomEmailGenerate()); // Email
		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("795429746");
		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(password);
		 driver.findElement(By.xpath("//input[@name='agree']")).click();
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		 Assert.assertFalse(driver.findElement(By.xpath("//a[normalize-space()='Success']")).isDisplayed());
	}
	@DataProvider(name = "passwords")
	public Object[] getpassword()
	{
		return new Object[] {
				"12345",
				"abcdefg",
				"123xyz",
				"AB1245",
				
		};
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
