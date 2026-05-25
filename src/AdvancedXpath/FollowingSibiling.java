package AdvancedXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FollowingSibiling {
  @Test
  public void xpath() throws InterruptedException { 
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	 
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
Thread.sleep(3000);
driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	  driver.findElement(By.xpath("//table[@cellpadding='3']//following-sibling::input")).sendKeys("selenium");

	 driver.findElement(By.xpath("//table[@cellpadding='3']//following-sibling::input//following::input[1]")).sendKeys("selenium");
	 
	 driver.findElement(By.xpath("//table[@cellpadding='3']//following-sibling::input//following::input[2]")).click();
}
}