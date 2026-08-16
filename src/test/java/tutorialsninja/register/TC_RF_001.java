package tutorialsninja.register;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Utils.CommonUtils;


public class TC_RF_001
{
	WebDriver driver;
	@Test
	 public void verifyRegisteringWithMandatoryFields()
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
		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("1587eoRT$#op");
		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("1587eoRT$#op");
		 driver.findElement(By.xpath("//input[@name='agree']")).click();
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		
		 //driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).isDisplayed();
		Assert.assertEquals(driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).isDisplayed(), true); //log out button check
		
		//Success display check
		Assert.assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Success']")).isDisplayed());
		
		String ExpectedHeading = "Your Account Has Been Created!";
		//driver.findElement(By.xpath("//div[@id='content']/h1")).getText();
		Assert.assertEquals(driver.findElement(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']")).getText(), ExpectedHeading);
		
		String ExpectedMessageOne = "Congratulations! Your new account has been successfully created!";
		String ExpectedMessageTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String ExpectedMessageThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String ExpectedMessageFour = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please contact us.";
		// Collect actual messages from the page
		List<WebElement> temp = driver.findElements(By.xpath("//div[@id='content']/p"));
		// Convert WebElements to Strings
		List<String> actualMessages = new ArrayList<>();
		for (WebElement el : temp) {
		    actualMessages.add(el.getText().trim());
		}
		// Compare one by one
		Assert.assertEquals(actualMessages.get(0), ExpectedMessageOne);
		Assert.assertEquals(actualMessages.get(1), ExpectedMessageTwo);
		Assert.assertEquals(actualMessages.get(2), ExpectedMessageThree);
		Assert.assertEquals(actualMessages.get(3), ExpectedMessageFour);
	 }
	
	
	
}
