package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_009 
{
	@Test
	public void RegisterWithExistingEmail()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Parag");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Saxena");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nirupam.majumdar@aot.edu.in");
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("8791256427");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		String expectedWarning = "Warning: E-Mail Address is already registered!";
		String actualWarning = driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		Assert.assertEquals(actualWarning, expectedWarning);
		//System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText());
		
		driver.close();
	}
}
