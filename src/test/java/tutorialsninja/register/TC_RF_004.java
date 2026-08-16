package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_004
{
	@Test
	public void proprtNotificationForMandatoryFields()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://tutorialsninja.com/demo");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		
		String expectedWarnningOfFirstName = "First Name must be between 1 and 32 characters!";
		String expectedWarnningOfLastName = "Last Name must be between 1 and 32 characters!";
		String expectedWarnningOfEmail = "E-Mail Address does not appear to be valid!";
		String expectedWarnningOfTeliphone = "Telephone must be between 3 and 32 characters!";
		String expectedWarnningOfPassword = "Password must be between 4 and 20 characters!";
		//String expectedWarnningOfConfirmPassword = "";
		String expectedWarnningOfPrivacyPolicy = "Warning: You must agree to the Privacy Policy!";
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]")).getText(), expectedWarnningOfFirstName);
		Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")).getText(), expectedWarnningOfLastName);
		Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText(), expectedWarnningOfEmail); 
		Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")).getText(), expectedWarnningOfTeliphone);
		Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Password must be between 4 and 20 characters!')]")).getText(), expectedWarnningOfPassword);
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText(), expectedWarnningOfPrivacyPolicy);
		
		driver.close();
	}
}
