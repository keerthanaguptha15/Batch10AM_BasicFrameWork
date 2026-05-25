package WorkingWithExce;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadingClass3 {
  @Test
  public void excelData() throws IOException  {
	  
	  FileInputStream f = new FileInputStream("C:\\TestData\\IPLmatchold.xls");
			  
	  HSSFWorkbook w = new HSSFWorkbook(f);
	  HSSFSheet sht = w.getSheet("AppData");
	  
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 	WebDriver driver =new ChromeDriver();
	       driver.manage().window().maximize();
	       
	       driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	       
	      driver.findElement(By.name("txtUserName")).sendKeys(sht.getRow(1).getCell(0).getStringCellValue());	      
	      driver.findElement(By.name("txtPassword")).sendKeys(sht.getRow(1).getCell(1).getStringCellValue());
	      driver.findElement(By.name("Submit")).click();
	 
	  String S = sht.getRow(0).getCell(0).getStringCellValue();
	  System.out.println(S);
	  
	  
	  
  }
  
}
