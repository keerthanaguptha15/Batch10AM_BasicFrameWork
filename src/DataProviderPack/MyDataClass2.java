package DataProviderPack;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;

public class MyDataClass2 {
  @Test(dataProvider = "getData")
  public void TestCase1(String n, String s) {
	  
	  //  System.setProperty("webdriver.edge.driver", "‪‪C:\\Users\\Keert\Downloads\\edgedriver_win32\\msedgedriver.exe");
	WebDriver driver =new EdgeDriver();
       driver.manage().window().maximize();
       		  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
      driver.findElement(By.name("txtUserName")).sendKeys(n);	      
      driver.findElement(By.name("txtPassword")).sendKeys(s);
      driver.findElement(By.name("Submit")).click();
 }
  

 
  
  @DataProvider
  public String[][]  getData() {
	  
	  String[][] A = new String[2][2];
	  A[0][0]="selenium";
	  A[0][1]="selenium";
	  A[1][0]="selenium";
	  A[1][1]="selenium";
	  return A;
  }
  }
 