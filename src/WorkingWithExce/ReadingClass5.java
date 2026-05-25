package WorkingWithExce;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.testng.annotations.Test;

public class ReadingClass5 {
  @Test
  public void exceldata()  {
	  try {
		FileInputStream f = new FileInputStream("");
	  } catch (FileNotFoundException e) {
		System.out.println("User Not provided a value file");
	  }

  }
}
