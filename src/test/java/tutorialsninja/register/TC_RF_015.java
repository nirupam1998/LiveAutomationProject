package tutorialsninja.register;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_015 
{
	WebDriver driver;
//	String url = "jdbc:mysql://localhost:3307/opencart";
//    String username = "root";
//    String password = "";  
	@Test
	public void ResgisterUserStoreInDB()
	{
		String url = "jdbc:mysql://localhost:3307/opencart";
	    String username = "root";
	    String password = "";
	    
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://localhost/opencart/");
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		String fristInputName = "Nirupam"; 
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(fristInputName);
		
		String lastInputName = "Majumdar"; 
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(lastInputName);
		
		String inputEmail = "wb.nirupam1998@gmail.com"; 
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(inputEmail);
		
		String inputPassword = "wb.nirupam1998@gmail.com"; 
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(inputPassword);
		
		Actions action = new Actions(driver);
		action.sendKeys(Keys.TAB).sendKeys(Keys.SPACE).build().perform();
		action.sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys(Keys.SPACE).sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
		
		try {

	            Connection con = DriverManager.getConnection(url, username, password);
	
	            Statement stmt = con.createStatement();
	
	            ResultSet rs = stmt.executeQuery(
	                "SELECT firstname, lastname, email FROM oc_customer");
	
	            while (rs.next()) {
	
	                System.out.println("First Name : " + rs.getString("firstname"));
	                System.out.println("Last Name  : " + rs.getString("lastname"));
	                System.out.println("Email Name  : " + rs.getString("email"));
	                
	                Assert.assertEquals(rs.getString("firstname"), fristInputName);
	                Assert.assertEquals(rs.getString("lastname"), lastInputName);
	                Assert.assertEquals(rs.getString("email"), inputPassword);
	            }
	
	            rs.close();
	            stmt.close();
	            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}
