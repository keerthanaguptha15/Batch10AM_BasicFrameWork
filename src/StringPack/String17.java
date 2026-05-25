package StringPack;

public class String17 {

	public static void main(String[] args) {
		
		String C = "Today is not monday and Tomorrow is not saturday Today we have exam";
		
		System.out.println(C.indexOf("is"));
		System.out.println(C.lastIndexOf("is"));
		System.out.println(C.indexOf("is",7));
		
		
		System.out.println(C.indexOf("To"));
		System.out.println(C.indexOf("To",5));
		System.out.println(C.indexOf("To", 27));
		
		
		
	}

}
