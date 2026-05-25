package ExceptionHandling;

import org.testng.annotations.Test;

public class ExceptionClass1 {
  @Test
  public void datacheck() {
	  
	  int h = 78;
	  int c=0 ;
	  int z=6;
	  try { 
		  System.out.println("The division of H and C is :"+(h/c));
		  	  }
	  catch(Exception myerr){
		  System.out.println("please dont divide with Zero");	  
		  
	  }
	  
	  System.out.println("The division of H and z is :"+(h/z));
	  
  }
  
  
}
