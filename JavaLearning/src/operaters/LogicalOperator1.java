package operaters;

public class LogicalOperator1 {
	public static void main(String[] args) {
		int age = 22;
		boolean graduationCompleted = true;
		
		if((age >= 21 && age < 35) && graduationCompleted) {
			System.out.println("Eligible for a Job");
		} else {
			System.out.println("Not Eligible for a Job");
		}
	}
}
