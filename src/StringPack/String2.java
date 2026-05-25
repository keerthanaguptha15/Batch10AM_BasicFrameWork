package StringPack;

public class String2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Car = "My car name is maruti";
           String name = "Hai";
           String S = "TV";
           System.out.println("The number of character in given string ="+name.length());
           System.out.println("The number of character in given string ="+Car.length());
           System.out.println(Car.charAt(15));
           System.out.println(S.toLowerCase().matches(".*[aeiou].*")); // check whether name contains vowel letters
       	
	}

}
