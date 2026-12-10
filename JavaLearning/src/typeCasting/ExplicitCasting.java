package typeCasting;

public class ExplicitCasting {
	public static void main(String[] args) {
		//Explicit casting also called as Narrowing casting
		//Explicit casting data will lose, and it converting larger type to lower type
		
		double salary = 250000.88;
		
		int result = (int) salary;
		System.out.println(result);
	}
}
