package typeCasting;

public class Implicit {
	public static void main(String[] args) {
		//Implicit type casting, safe, no data loss
		//no need type casting
		
		int number = 100;
		double result = number;
		
		byte a = 12;
		int b = a;
		
		System.out.println(result);
		System.out.println(b);
	}
}
