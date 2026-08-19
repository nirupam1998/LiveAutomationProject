package tutorialsninja.register;

import java.io.IOException;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TC_RF_10_V2 
{
	WebDriver driver;
	@Test
	public void tryRegisterWithWrongFormatingEmail() throws IOException, InterruptedException 
	{
		//driver = new ChromeDriver();
		driver = new EdgeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();

		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Parag");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Saxena");
		
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("8791256427");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		//send "nirupam.majumdar"
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nirupam.majumdar");
		try {
			String expecteddWarringMessageOne= "Please include an '@' in the email address. 'nirupam.majumdar' is missing an '@'.";
			String actualdWarringMessageOne = driver.findElement(By.xpath("//input[@id='input-email']")).getAttribute("validationMessage");
			Assert.assertEquals(expecteddWarringMessageOne, actualdWarringMessageOne);
		}catch(Exception e) {
			String expecteddWarringMessageOne= "E-Mail Address does not appear to be valid!";
			String actualdWarringMessageOne = driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
			Assert.assertEquals(expecteddWarringMessageOne, actualdWarringMessageOne);
		}
		
		
		Thread.sleep(4000);
		
		// send "nmajumdar@"
		driver.findElement(By.xpath("//input[@id='input-email']")).clear();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nmajumdar@");
		String expecteddWarringMessageTwo= "E-Mail Address does not appear to be valid!";
		String actualdWarringMessageTwo = driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
		Assert.assertEquals(expecteddWarringMessageTwo, actualdWarringMessageTwo);
		
		Thread.sleep(4000);
		// send "nmajumdar@gmail"
		driver.findElement(By.xpath("//input[@id='input-email']")).clear();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nmajumdar@gmail");
		String expecteddWarringMessageThree= "E-Mail Address does not appear to be valid!";
		String actualdWarringMessageThree = driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
		Assert.assertEquals(expecteddWarringMessageThree, actualdWarringMessageThree);
		
		Thread.sleep(4000);
		// send "nmajumdar@gmail."
		driver.findElement(By.xpath("//input[@id='input-email']")).clear();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nmajumdar@gmail.");
		try {			
			String expecteddWarringMessageFour= "'.' is used at a wrong position in 'gmail.'.";
			String actualdWarringMessageFour = driver.findElement(By.xpath("//input[@id='input-email']")).getAttribute("validationMessage");
			Assert.assertEquals(expecteddWarringMessageFour, actualdWarringMessageFour);
		} catch(Exception e) {
			
			String expecteddWarringMessageFour= "E-Mail Address does not appear to be valid!";
			String actualdWarringMessageFour = driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
			Assert.assertEquals(expecteddWarringMessageFour, actualdWarringMessageFour);
		}
				
		//System.out.println(actualdWarringMessageFour);
	}
	
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
