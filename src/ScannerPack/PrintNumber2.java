package ScannerPack;

import java.util.Scanner;

import org.testng.annotations.Test;

public class PrintNumber2 {
  @Test
  public void ageCheck() {
	  Scanner K = new Scanner(System.in);
	  int firstnum = K.nextInt();
	  for(int i=firstnum;i<=100;i++)
	  {
		  System.out.println(i);
	  }
  }
}
