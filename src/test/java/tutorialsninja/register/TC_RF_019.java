package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.CommonUtils;

public class TC_RF_019 
{
	WebDriver driver;

	@Test
	public void RegisterWithLeadingTelling() 
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		 String enterFirstname = "     Nirupam    ";
		 String enterLastname = "    Majumdar   ";
		 String enterTelephone = "   795429746   ";
		 String enterEmail = "   "+ CommonUtils.randomEmailGenerate() + "   ";
		 driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(enterFirstname);
		 driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(enterLastname);
		 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(enterEmail); // Email
		 driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(enterTelephone);
		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("1897345976");
		 driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("1897345976");
		 driver.findElement(By.xpath("//input[@name='agree']")).click();
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 
		 driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
		 driver.findElement(By.xpath("//a[normalize-space()='Edit your account information']")).click();
		 
		 if(driver.findElement(By.xpath("//h1[normalize-space()='My Account Information']")).isDisplayed())
		 {
			 WebElement fname = driver.findElement(By.xpath("//input[@id='input-firstname']"));
			 WebElement lname = driver.findElement(By.xpath("//input[@id='input-lastname']"));
			 WebElement email = driver.findElement(By.xpath("//input[@id='input-email']"));
			 WebElement telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
			 
			 SoftAssert softAssert = new SoftAssert();
			 softAssert.assertEquals(fname.getDomAttribute("value"),enterFirstname.trim());
			 softAssert.assertEquals(lname.getDomAttribute("value"), enterLastname.trim());
			 softAssert.assertEquals(telephone.getDomAttribute("value"),enterTelephone.trim());
			 softAssert.assertEquals(email.getDomAttribute("value"), enterEmail.trim());
			 softAssert.assertAll();
		 }

	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
