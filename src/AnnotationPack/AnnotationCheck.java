package AnnotationPack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class AnnotationCheck {
  @Test
  public void TestCase() {
	  
	  System.out.println("I am Normal");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("I am before method");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("I am after method");
  }
  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("I am before suite");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("I am before class");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("I am after class");
  }
  @AfterSuite
  public void afterSuite() {
	  System.out.println("I am after suite");
  }
  @BeforeTest
  public void beforeTest() {
	  System.out.println("I am before Test");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("I am after test");
  }

 

  

}
