package ScreenShotPack;
import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;
import java.io.File;


public class ScreenShotClass2 {
	public static WebDriver driver;
  @Test
  public void myscreenshot() throws InterruptedException, IOException {
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	   driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	  Thread.sleep(3000);
	  ss("Home_Page");  
	   	  driver.findElement(By.xpath("//input[@type='text']")).sendKeys("selenium");	
	 	  driver.findElement(By.xpath("//input[@tabindex='2']")).sendKeys("selenium"); 	 
		  Thread.sleep(3000);
		  ss("UserName_pwd");

	   	 driver.findElement(By.xpath("//input[@type='Submit']")).click();
		  Thread.sleep(2000);
		  	  ss("After_Login");
  }
  
  public void ss(String K) throws IOException
  {
	  	  
	 File S3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 File T3=new File("C:\\Users\\Keert\\OneDrive\\Desktop\\kk\\ScreenShotProofsOHRM\\" +K +".jpg");
	 FileHandler.copy(S3, T3);
	
  }
  
  
}
