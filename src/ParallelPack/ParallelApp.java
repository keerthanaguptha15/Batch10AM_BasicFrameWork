package ParallelPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ParallelApp {
  @Test
  public void Google() throws InterruptedException {
	  System.out.println("The Google method running track"+ Thread.currentThread().getId());
	 
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000); 

	  driver.get("https://www.google.com/");
	  
	      }
  @Test
  public void OrangeHrm() throws InterruptedException {
	  System.out.println("The div method running track"+ Thread.currentThread().getId());
	 	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	 
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	   	  driver.findElement(By.name("txtUserName")).sendKeys("selenium");
	  driver.findElement(By.name("txtPassword")).sendKeys("selenium");
	   
	   
	  }

}