package JSExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JSExecutorClass3 {
  @Test
  public void xpath() throws InterruptedException {
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
	  driver.get("https://www.amazon.in/");
	  Thread.sleep(3000);
     ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView()",driver.findElement(By.linkText("Fulfilment by Amazon")));
	  Thread.sleep(3000);
	  ((JavascriptExecutor)driver).executeScript("arguments[0].click()",driver.findElement(By.linkText("Fulfilment by Amazon")));
	  Thread.sleep(2000);
	 
	  	   	driver.quit();
  }
}
