package ScreenShotPack;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.devtools.v145.filesystem.model.File;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;
import java.io.File;


public class ScreenShotClass1 {
  @Test
  public void myscreenshot() throws InterruptedException, IOException {
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	  
	  // screen shot 1
	 File S1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 File T1=new File("C:\\Users\\Keert\\OneDrive\\Desktop\\kk\\ScreenShotProofsOHRM\\Homepage.jpg");
	 FileHandler.copy(S1, T1);
	   	  driver.findElement(By.xpath("//input[@type='text']")).sendKeys("selenium");	
	 	  driver.findElement(By.xpath("//input[@tabindex='2']")).sendKeys("selenium");
	   	// screenshot2
	 File S2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 File T2=new File("C:\\Users\\Keert\\OneDrive\\Desktop\\kk\\ScreenShotProofsOHRM\\UserNamePwd.jpg");
	 FileHandler.copy(S2, T2);
		   	 
	   	 driver.findElement(By.xpath("//input[@type='Submit']")).click();
	  //screenshot3
	   	 File S3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 File T3=new File("C:\\Users\\Keert\\OneDrive\\Desktop\\kk\\ScreenShotProofsOHRM\\AfterLogin.jpg");
		 FileHandler.copy(S3, T3);
		
	  driver.quit();
	  
  }
  
  
  
}
