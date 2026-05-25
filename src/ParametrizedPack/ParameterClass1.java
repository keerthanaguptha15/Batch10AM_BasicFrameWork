package ParametrizedPack;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterClass1 {
	public static WebDriver driver;
  @Parameters({"myBro","UN","PWD"})
	  @Test
	  public void myBrowser(String myBro, String UN,String PWD){
		
	 if(myBro.equals("EB")) {
		  
		 //  System.setProperty("webdriver.edge.driver", "‪‪C:\\Users\\Keert\Downloads\\edgedriver_win32\\msedgedriver.exe");
		  driver =new EdgeDriver();
	       driver.manage().window().maximize();
	       		  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	      driver.findElement(By.name("txtUserName")).sendKeys(UN);	      
	      driver.findElement(By.name("txtPassword")).sendKeys(PWD);
	      driver.findElement(By.name("Submit")).click();
	 }
	 else{
	      
		  System.setProperty("webdriver.chrome.driver", "‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
			  driver =new ChromeDriver();
		       driver.manage().window().maximize();

			  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		      driver.findElement(By.name("txtUserName")).sendKeys("selenium");	      
		      driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		      driver.findElement(By.name("Submit")).click();
	}
	  }

	  
	

	  
  }

