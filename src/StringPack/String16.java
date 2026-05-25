package StringPack;

public class String16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Car = "My Car reno:9876 and Engine Number is 67*#23&?king213";
		System.out.println(Car);

	//	String nums = Car.replaceAll("[0-9]","X");
	String nums = Car.replaceAll("[^a-zA-Z0-9]","");
		
				
				System.out.println(nums);
		
		
	}

}
