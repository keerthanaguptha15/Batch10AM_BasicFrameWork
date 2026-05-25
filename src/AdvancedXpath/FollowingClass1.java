package AdvancedXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FollowingClass1 {
	 @Test
	  public void xpath() throws InterruptedException { 
		  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	driver.findElement(By.xpath("//input[contains(@name, 'xtU')]")).sendKeys("selenium");

		 driver.findElement(By.xpath("//input[@name='txtUserName']//following::input[1]")).sendKeys("selenium");
		 
		 driver.findElement(By.xpath("//input[contains(@value, 'og')]")).click();
	System.out.println(driver.findElement(By.xpath("//li[text()='Welcome selenium']")).getText());
  }
}
