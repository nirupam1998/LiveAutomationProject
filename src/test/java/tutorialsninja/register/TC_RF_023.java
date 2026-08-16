package tutorialsninja.register;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;



public class TC_RF_023 
{
	WebDriver driver;
	@Test
	public  void clickLinksOnRegisterPage() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		
		driver.findElement(By.xpath("//i[@class='fa fa-phone']")).click(); //Click Phone sign in header
		Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Contact Us']")).isDisplayed());
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[normalize-space()='Contact Us']")).click(); // click Contact Us in footer
		Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Contact Us']")).isDisplayed());
		driver.navigate().back();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//b[normalize-space()='Privacy Policy']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='×']")));
		element.click();
		driver.navigate().back();
		
		driver.findElement(By.xpath("//i[@class='fa fa-heart']")).click(); //heart sign in header
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='account-login']//li[3]")).isDisplayed()); //login page validation
		driver.navigate().back();
		
		
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();  // Click search button
		Assert.assertTrue(driver.findElement(By.xpath("//h1[normalize-space()='Search']")).isDisplayed());  //Search page  validation
		driver.navigate().to("https://tutorialsninja.com/demo/index.php?route=account/register");
		
		//driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Login']")).click();
	    wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='list-group-item'][normalize-space()='Login']"))).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());  //login page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Forgotten Password']")).click(); //Click Forgot Password Button
		Assert.assertTrue(driver.findElement(By.xpath("//legend[normalize-space()='Your E-Mail Address']")).isDisplayed()); // Forgot Password page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='My Account']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());  //login page validation
		driver.navigate().back();
		
		
		driver.findElement(By.xpath("//a[normalize-space()='Address Book']")).click(); // click address book
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Wish List']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Order History']")).click(); // click order history
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[normalize-space()='Downloads']")).click(); // click download
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[normalize-space()='Recurring payments']")).click(); // Click recurring button
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
		
		
		driver.findElement(By.xpath("//a[normalize-space()='Reward Points']")).click(); // Click Reward point
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
		
		driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Returns']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']")).isDisplayed());//login page validation
		driver.navigate().back();
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
