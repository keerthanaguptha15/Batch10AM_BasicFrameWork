package ExceptionHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ExceptionClass2 {
  @Test
  public void datacheck() throws InterruptedException {
	  
	  int h = 78;
	  int c=0 ;
	  int z=6;
	  try { 
		  System.out.println("The division of H and C is :"+(h/c)); 
		  	  }
	  catch(Exception myerr){
		  System.out.println("The original exception is :"+myerr.getMessage());	  
		  
	  }
	  
	  System.out.println("The division of H and z is :"+(h/z));
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	   	  driver.findElement(By.xpath("//html/body/form/table/tbody/tr/td[2]/table/tbody/tr/td[2]/table/tbody/tr[2]/td[2]/input")).sendKeys("selenium");
	 
	   	 driver.findElement(By.xpath("//html/body/form/table/tbody/tr/td[2]/table/tbody/tr/td[2]/table/tbody/tr[3]/td[2]/input")).sendKeys("selenium");
	   	 
	   	 driver.findElement(By.xpath("//html/body/form/table/tbody/tr/td[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/input")).click();

	  
  }
  
  
}
