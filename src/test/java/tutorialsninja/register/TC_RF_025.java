package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TC_RF_025 
{
	WebDriver driver;
	@Test
	public void MisliniousCheckInRegisterAccountPage()
	{
		driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://tutorialsninja.com/demo/");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.findElement(By.xpath("//a[@title='My Account']")).click();
		 driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		 //Check URL
		 String expectedURL = "https://tutorialsninja.com/demo/index.php?route=account/register";
		 Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
		 // Check Title
		 String expectedTitle = "Register Account";
		 Assert.assertEquals(driver.getTitle() , expectedTitle);
		 
		 String pageHeading = "Register Account";
		 Assert.assertEquals(driver.findElement(By.xpath("//h1[normalize-space()='Register Account']")).getText(), pageHeading);
		 
		 String breadcrumb = "Register";
		 Assert.assertEquals(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Register']")).getText(), breadcrumb);
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
