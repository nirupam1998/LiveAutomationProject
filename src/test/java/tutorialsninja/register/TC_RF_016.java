package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;


public class TC_RF_016 
{
	WebDriver driver;
	@Test
	public void registerMandatoryFieldsOnlySpace()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		
		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(" ");
		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(" ");
		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(" "); // Email
		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(" ");
		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(" ");
		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(" ");
		 driver.findElement(By.xpath("//input[@name='agree']")).click();
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		 String FNameExpectedWarring = "First Name must be between 1 and 32 characters!";
		 String lastNameExpectedWarring = "Last Name must be between 1 and 32 characters!";
		 String emailExpectedWarring = "E-Mail Address does not appear to be valid!";
		 String telePhoneExpectedWarring = "Telephone must be between 3 and 32 characters!";
		 String passwordExpectedWarring = "Password must be between 4 and 20 characters!";
		 
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]")).getText(), FNameExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")).getText(), lastNameExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText(), emailExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")).getText(), telePhoneExpectedWarring);
		 Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Password must be between 4 and 20 characters!')]")).getText(), passwordExpectedWarring);
	}
	
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
