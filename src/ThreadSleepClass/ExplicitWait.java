package ThreadSleepClass;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ExplicitWait {
  @Test
  public void Implicit() throws InterruptedException {
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	  WebDriver driver = new ChromeDriver();
	//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(11));
	  driver.manage().window().maximize();
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
   	  driver.findElement(By.xpath("//input[@type='text']")).sendKeys("selenium");
 
   	 driver.findElement(By.xpath("//input[@tabindex='2']")).sendKeys("selenium");
   	 
   	 WebElement W = new WebDriverWait(driver,Duration.ofSeconds(13)).until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='Submit']")));
   //	 driver.findElement(By.xpath("//input[@type='Submit']")).click();
   	 W.click();

  }
}
 