package SkipPack;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class FruitsName2 {
  @Test
  public void mango(){
	  System.out.println("Hi i am mango");
	    }
  @Test
  public void orange(){
	  System.out.println("Hi i am orange");
	    }
  @Test
  public void IceApple(){
	  System.out.println("Hi i am IceApple");
	    }
  @Test
  public void WaterMelon(){
	  System.out.println("Hi i am WaterMelon");
	    }
  @Test
  public void jackfruit(){
	  throw new SkipException("Please donot run with methods name as jackfruit");
	  //System.out.println("Hi i am jackfruit"); // unreachable code
	    }
  @Test
  public void grapes(){
	  System.out.println("Hi i am grapes");
	    }
  @Test (enabled = false)
  public void Guava(){
	  System.out.println("Hi i am Guava");
	    }
  @Test
  public void blueberry(){
	  System.out.println("Hi i am blueberry");
	    }
  @Test  
  public void Sapota(){
	  System.out.println("Hi i am Sapota");
	    }
  
  @Test
  public void lichi(){
	  System.out.println("Hi i am lichi");
	    }
  @Test
  public void agecheck(){
	  int age = 13;
	    if(age<18)
	    {
	    	throw new SkipException("Candidate is not elgible to vote");
	    }
	    else
	    {
	    	System.out.println("Please utilize your vote");
	    }
	  System.out.println("");
	    }
  
  
  
}
