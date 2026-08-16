package tutorialsninja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;

public class TC_RF_012
{
	WebDriver driver;
	@Test
	public void registerByKeboradKeys()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		Actions action = new Actions(driver);
		for(int i=1;i<=23;i++) {
			action.sendKeys(Keys.TAB).perform();
		}
		
		action.sendKeys("Nirupam")
				.sendKeys(Keys.TAB).sendKeys("Majumdar")
				.sendKeys(Keys.TAB).sendKeys(CommonUtils.randomEmailGenerate())
				.sendKeys(Keys.TAB).sendKeys("9623457216")
                .sendKeys(Keys.TAB).sendKeys("ntOV3NLHlcbld9Dy")
                .sendKeys(Keys.TAB).sendKeys("ntOV3NLHlcbld9Dy")
                .sendKeys(Keys.TAB).sendKeys(Keys.LEFT)
                .sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys(Keys.SPACE).pause(Duration.ofSeconds(5))
                .sendKeys(Keys.TAB).sendKeys(Keys.ENTER)
				.perform();
		
	}
	@AfterMethod
	void tearDown() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.close();
	}
}
