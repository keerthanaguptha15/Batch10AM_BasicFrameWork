package ParallelPack;

import org.testng.annotations.Test;

public class Parallelclass2 {
  @Test
  public void Add() throws InterruptedException {
	  System.out.println("The add method running track :"+ Thread.currentThread().getId());
	  int a=19;
	  int b=84;
	  Thread.sleep(3000); 
	  
  System.out.println("The sum of a and b is "+(a+b));
  }
  @Test
  public void division() throws InterruptedException {
	  System.out.println("The div method running track :"+ Thread.currentThread().getId());

	  int a=92;
	  int b=13;
	  Thread.sleep(3000); 
	  
  System.out.println("The division of a and b is : "+(a/b));
  }

  @Test
  public void multiple() throws InterruptedException {
	  System.out.println("The mul method running track :"+ Thread.currentThread().getId());

	  int a=55;
	  int b=14;
	  Thread.sleep(3000); 
	  
  System.out.println("The multiplication of a and b is "+(a*b));
  }
  @Test
  public void sub() throws InterruptedException {
	  System.out.println("The sub method running track :"+ Thread.currentThread().getId());

	  int a=89;
	  int b=45;
	  Thread.sleep(3000); 
	  
  System.out.println("The sub of a and b "+(a-b));
  }

}
