package LogicalThinkingPrograms;

public class Factorial {
	public static void main(String[] args) {
		int Factorial = 5;
		int fact = 1;
		
		for(int i = 5; i >= 1; i--) {
			fact = fact * i;
		}
		System.out.println("Factorial of " + Factorial + " is: " + fact);
	}
}
