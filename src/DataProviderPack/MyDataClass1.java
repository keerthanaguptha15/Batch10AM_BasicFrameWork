package DataProviderPack;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class MyDataClass1 {
	
  @Test(dataProvider = "dp")
  public void TestCase(String n, String s) {
	  System.out.println("N--->"+n);
	  System.out.println("S--->"+s);
	  
  }

  
  
  
  
  @DataProvider
  public String[][]  dp() {
	  
	  String[][] A = new String[2][2];
	  A[0][0]="ZeroZero";
	  A[0][1]="zeroone";
	  A[1][0]="onezero";
	  A[1][1]="oneone";
	  return A;
	  
   
    }
  }
