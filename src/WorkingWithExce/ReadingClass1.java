package WorkingWithExce;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadingClass1 {
  @Test
  public void excelData() throws IOException  {
	  
	  FileInputStream f = new FileInputStream("C:\\TestData\\IPLmatch.xlsx");
	  XSSFWorkbook w = new XSSFWorkbook(f);
	  XSSFSheet sht = w.getSheet("player");
	  String S = sht.getRow(0).getCell(0).getStringCellValue();
	  System.out.println(S);
	  
	  
	  
  }
  
}
