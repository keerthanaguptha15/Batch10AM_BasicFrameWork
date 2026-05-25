package StringPack;

public class String3 {

	public static void main(String[] args) {
 
		String Car = "My car name is maruti";
           String name = "Hai";
           System.out.println("The number of character in given string"+name.length());
           
     /*     for(int r=0;r<name.length();r++)
           {
        	   System.out.println(name.charAt(r));
           }*/
           
          for(int r=Car.length()-1;r>=0;r--)
               
           {
        	   System.out.println(Car.charAt(r));  // reverse a string
               
           }
           
	}	

}
