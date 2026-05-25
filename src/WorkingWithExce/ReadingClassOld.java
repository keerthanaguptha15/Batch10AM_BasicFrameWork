package WorkingWithExce;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.testng.annotations.Test;

public class ReadingClassOld {
  @Test
  public void excelData() throws IOException  {
	  
	  FileInputStream f = new FileInputStream("C:\\TestData\\IPLmatchold.xls");
	  HSSFWorkbook w = new HSSFWorkbook(f);
	  HSSFSheet sht = w.getSheet("player");
	  System.out.println("The last row in the excelsheet is "+(sht.getLastRowNum()+1));
	  
	  for (int t=0; t<=sht.getLastRowNum();t++)
	  {
	  String S = sht.getRow(t).getCell(0).getStringCellValue();
	  System.out.println(S);
	  
	  }
	
	  
  }
  
}
