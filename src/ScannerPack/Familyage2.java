package ScannerPack;

import java.util.Scanner;

import org.testng.annotations.Test;

public class Familyage2 {
  @Test
  public void ageCheck() {
	  Scanner T = new Scanner(System.in);
	 
	  int sonage =  T.nextInt();
	  int fatherage= sonage+27;
	  System.out.println("the son age is"+sonage);
	  System.out.println("the father age is"+fatherage);
		
  }
  
}
