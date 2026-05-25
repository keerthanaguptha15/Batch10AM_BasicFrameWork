package XpathPack;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
;

public class RelativePath {
  @Test
  public void Xpath() throws InterruptedException {
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	   	  driver.findElement(By.xpath("//input[@type='text']")).sendKeys("selenium");
	 
	   	 driver.findElement(By.xpath("//input[@tabindex='2']")).sendKeys("selenium");
	   	 
	   	 driver.findElement(By.xpath("//input[@type='Submit']")).click();

  
	  	    }
}

