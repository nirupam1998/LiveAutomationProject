package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;



public class TC_RF_020 
{
	WebDriver driver;
	@Test
	public void privacyCheckBoxNotSelectedByDefault()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		WebElement privacyCheckBox = driver.findElement(By.xpath("//input[@name='agree']"));
		
		Assert.assertFalse(privacyCheckBox.isSelected());
		
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
