package WorkingWithExce;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WritingClass1 {
  @Test
  public void excelData() throws IOException  {
	  
	  FileInputStream f = new FileInputStream("C:\\TestData\\IPLmatch.xlsx");
			  XSSFWorkbook w = new XSSFWorkbook(f); // workBook
	  XSSFSheet sht = w.getSheet("VolleyBall");// worksheet
	
	  XSSFRow r0 = sht.createRow(0);
	  XSSFCell r0c0 = r0.createCell(0);	
	
	  r0c0.setCellValue("good morning");
	  FileOutputStream fos = new FileOutputStream("C:\\TestData\\IPLmatch.xlsx");
	  w.write(fos);
  }
  
}
