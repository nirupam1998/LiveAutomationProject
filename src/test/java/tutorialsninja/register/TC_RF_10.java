package tutorialsninja.register;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

public class TC_RF_10 
{
	@Test
	public void tryRegisterWithWrongFormatingEmail() throws IOException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();		
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Parag");
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Saxena");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("nirupam.majumdar");
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("8791256427");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("P8PQa");
		driver.findElement(By.xpath("//label[normalize-space()='No']")).click(); // Newsletter No
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
//		// 1. Remove focus from the input field to remove the blinking cursor '|'
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("document.activeElement.blur();");
		
		WebElement form_element = driver.findElement(By.xpath("//form[@class='form-horizontal']"));
		File screenshot = form_element.getScreenshotAs(OutputType.FILE);  //take Screenshot
		FileUtils.copyFile(screenshot, new File("screenshots/ss1Actual.png")); // copy taken file in folder screenshots/
		
		Thread.sleep(3000);
		File expectedFile = new File(System.getProperty("user.dir") + "/screenshots/ss1Expected.png");
		File actualFile = new File(System.getProperty("user.dir") + "/screenshots/ss1Actual.png");
		
		BufferedImage expected = ImageIO.read(expectedFile);
        BufferedImage actual = ImageIO.read(actualFile);
      
        
        // Run comparison
        ImageDiffer imgDiffer = new ImageDiffer();
        ImageDiff diff = imgDiffer.makeDiff(expected, actual);
        
       // System.out.println(diff.hasDiff());
        Assert.assertFalse(diff.hasDiff());
	}
}
