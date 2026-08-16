package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;

public class TC_RF_018 
{
	WebDriver driver;
	@Test
	public void RF_FieldHightWidthCheck()
	{
		//driver = new EdgeDriver();
		driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://tutorialsninja.com/demo/");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.findElement(By.xpath("//a[@title='My Account']")).click();
		 driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		 
		 
		 //========================First Name validation===========================================
		 WebElement firstName = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		 String expectedHeight =  "34px";
		 String expectedWidth = "701.25px";
		 Assert.assertEquals(firstName.getCssValue("height"), expectedHeight);
		 Assert.assertEquals(firstName.getCssValue("width"), expectedWidth);
		 
		 //Nothing pass
		 firstName.sendKeys("");
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 String expectedWarnning = "First Name must be between 1 and 32 characters!";
		 Assert.assertEquals(CommonUtils.getValidationMessage(driver, "//div[contains(text(),'First Name must be between 1 and 32 characters!')]").getText(),expectedWarnning);
		 
		 // Single char pass
		 firstName = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		 firstName.clear();
		 firstName.sendKeys("a");
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 try {
			 //Assert.assertFalse(driver.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]")).isDisplayed());
			 Assert.assertFalse(CommonUtils.getValidationMessage(driver, "//div[contains(text(),'First Name must be between 1 and 32 characters!')]").isDisplayed(),expectedWarnning);
		 }catch(Exception e) {
			Assert.assertTrue(true); 
		 }
		 
		// 16 char pass
		firstName = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		firstName.clear();
		firstName.sendKeys("aaaabbbbccccdddd");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
		 			CommonUtils.getValidationMessage(driver, "//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
					.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		
		// 32 char pass
		firstName = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		firstName.clear();
		firstName.sendKeys("aaaabbbbccccddddaaaabbbbccccdddd");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils.getValidationMessage(driver, "//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
					.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		// 33 char pass
		firstName = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		firstName.clear();
		firstName.sendKeys("aaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccdddde");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils.getValidationMessage(driver, "//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
				.isDisplayed());
		//========================Last Name validation===========================================
		 WebElement lasttName = driver.findElement(By.xpath("//input[@id='input-lastname']"));
		 expectedHeight =  "34px";
		 expectedWidth = "701.25px";
		 Assert.assertEquals(lasttName.getCssValue("height"), expectedHeight);
		 Assert.assertEquals(lasttName.getCssValue("width"), expectedWidth);
		 
		 //Nothing pass
		 lasttName.sendKeys("");
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 expectedWarnning = "Last Name must be between 1 and 32 characters!";
		 Assert.assertEquals(CommonUtils.getValidationMessage(driver, "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]").getText(),expectedWarnning);
		 
		 // Single char pass
		 lasttName = driver.findElement(By.xpath("//input[@id='input-lastname']"));
		 lasttName.clear();
		 lasttName.sendKeys("a");
		 driver.findElement(By.xpath("//input[@value='Continue']")).click();
		 try {
				Assert.assertFalse(CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
						.isDisplayed());
			} catch (Exception e) {
				Assert.assertTrue(true);
			}				
		 
		// 16 char pass
		 lasttName = driver.findElement(By.xpath("//input[@id='input-lastname']"));
		 lasttName.clear();
		 lasttName.sendKeys("aaaabbbbccccdddd");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils.getValidationMessage(driver, "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
					.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		
		// 32 char pass
		lasttName = driver.findElement(By.xpath("//input[@id='input-lastname']"));
		lasttName.clear();
		lasttName.sendKeys("aaaabbbbccccddddaaaabbbbccccdddd");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils.getValidationMessage(driver, "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
					.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		// 33 char pass
		lasttName = driver.findElement(By.xpath("//input[@id='input-lastname']"));
		lasttName.clear();
		lasttName.sendKeys("aaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccddddaaaabbbbccccdddde");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils.getValidationMessage(driver, "//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
				.isDisplayed());
		// ========================Telephone Name validation===========================================
		WebElement telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		expectedHeight = "34px";
		expectedWidth = "701.25px";
		Assert.assertEquals(telephone.getCssValue("height"), expectedHeight);
		Assert.assertEquals(telephone.getCssValue("width"), expectedWidth);

		// Nothing pass
		telephone.sendKeys("");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		expectedWarnning = "Telephone must be between 3 and 32 characters!";
		Assert.assertEquals(
				CommonUtils.getValidationMessage(driver,
						"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]").getText(),
				expectedWarnning);

		// Single char pass
		telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		telephone.clear();
		telephone.sendKeys("1");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
						.isDisplayed());

		// 2 digit no pass
		telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		telephone.clear();
		telephone.sendKeys("12");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
						.isDisplayed());

		// 3 digit no. pass
		telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		telephone.clear();
		telephone.sendKeys("125");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		// 16 digit no pass
		telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		telephone.clear();
		telephone.sendKeys("1234123412341234");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}

		// 32 digit no pass
		telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		telephone.clear();
		telephone.sendKeys("12341234123412341234123412341234");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		try {
			Assert.assertFalse(
					CommonUtils
							.getValidationMessage(driver,
									"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
							.isDisplayed());
		} catch (Exception e) {
			Assert.assertTrue(true);
		}
		// 33 digit no. pass
		telephone = driver.findElement(By.xpath("//input[@id='input-telephone']"));
		telephone.clear();
		telephone.sendKeys("123412341234123412341234123412333");
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(
				CommonUtils
						.getValidationMessage(driver,
								"//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
						.isDisplayed());
	}
	
	
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
