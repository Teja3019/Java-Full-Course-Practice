package ConditionalStatements;

public class NestedIfExample {
	public static void main(String[] args) {
		int age = 25;
		boolean graduationCompleted = true;

		if (age >= 18) {
			if (graduationCompleted) {
				System.out.println("Eligible for Job");
			} else {
				System.out.println("Graduation Not Completed");
			}
		} else {
			System.out.println("Age Criteria Not Satisfied");
		}
	}
}
