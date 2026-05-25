package WorkingWithExce;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WritingClass2 {
  @Test
  public void excelData() throws IOException {
	  
	  FileInputStream f = new FileInputStream("C:\\TestData\\IPLmatch.xlsx");
		  XSSFWorkbook w = new XSSFWorkbook(f); // workBook
	  XSSFSheet sht = w.getSheet("VolleyBall");// worksheet
	
	  XSSFRow r0 = sht.createRow(0);
	  XSSFCell r0c0 = r0.createCell(0);	
	
	  r0c0.setCellValue("good morning");
	  
	  XSSFRow r5 = sht.createRow(5);
	  XSSFCell r5c15 = r5.createCell(15);	
	
	  XSSFRow r10 = sht.createRow(10);
	  XSSFCell r10c16 = r10.createCell(16);	
	
	  r5c15.setCellValue("Tommorow is not monday");
	  r10c16.setCellValue("Tommorow is not sunday");

	  FileOutputStream fos = new FileOutputStream("C:\\TestData\\IPLmatch.xlsx");
		   w.write(fos);
  }
  
}
