package GroupTesting;

import org.testng.annotations.Test;

public class GroupTestingClass {
  @Test (groups = "UT")
  public void TestCase1Class1() {
	  System.out.println("Hai I am Test Case 1 -- Class 1---Unit");
  }
  @Test (groups = "Reg")
  public void TestCase2Class1() {
	  System.out.println("Hai I am Test Case 2 -- Class 1---Reg");
  }
  @Test (groups = "ST")
  public void TestCase3Class1() {
	  System.out.println("Hai I am Test Case 3 -- Class 1---System");
  }
  @Test  (groups = "Reg")
  public void TestCase4Class1() {
	  System.out.println("Hai I am Test Case 4 -- Class 1---Reg");
  }
  @Test  (groups = "Reg")
  public void TestCase5Class1() {
	  System.out.println("Hai I am Test Case 5 -- Class 1---Reg");
  }
  @Test (groups = "UT")
  public void TestCase6Class1() {
	  System.out.println("Hai I am Test Case 6 -- Class 1---Unit");
  }
	  @Test  (groups = "Reg")
	  public void TestCase7Class1() {
		  System.out.println("Hai I am Test Case 7 -- Class 1---Reg");
	  } @Test  (groups = "Reg")
	  public void TestCase8Class1() {
		  System.out.println("Hai I am Test Case 8 -- Class 1---Reg");
	  } @Test (groups = "UT")
	  public void TestCase9Class1() {
		  System.out.println("Hai I am Test Case 9 -- Class 1---Unit");
	  }
	  @Test (groups = "ST")
	  public void TestCase10Class1() {
		  System.out.println("Hai I am Test Case 10 -- Class 1---System");
	  } @Test (groups = "UT")
	  public void TestCase11Class1() {
		  System.out.println("Hai I am Test Case 11 -- Class 1---Unit");
	  } @Test (groups = "ST")
	  public void TestCase12Class1() {
		  System.out.println("Hai I am Test Case 12 -- Class 1---System");
	  } @Test (groups = "UT")
	  public void TestCase13Class1() {
		  System.out.println("Hai I am Test Case 13 -- Class 1---Unit");
	  }
	  @Test (groups = "ST")
	  public void TestCase14Class1() {
		  System.out.println("Hai I am Test Case 14 -- Class 1---System");
	  }
	  @Test
	  public void TestCase15Class1() {
		  System.out.println("Hai I am Test Case 15 -- Class 1---Unit");
	  }
	  @Test (groups = "ST")
	  public void TestCase16Class1() {
		  System.out.println("Hai I am Test Case 16 -- Class 1---System");
	  }
}
