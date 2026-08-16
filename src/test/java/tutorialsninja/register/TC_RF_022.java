package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;



public class TC_RF_022
{
	WebDriver driver;
	@Test
	public void checkPriorityHiddenMode()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		WebElement password = driver.findElement(By.xpath("//input[@id='input-password']"));
		WebElement confirmPassword = driver.findElement(By.xpath("//input[@id='input-confirm']"));
		
		Assert.assertEquals(password.getDomAttribute("type"),"password");
		Assert.assertEquals(confirmPassword.getDomAttribute("type"),"password");
		
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
