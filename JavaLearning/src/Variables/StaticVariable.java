package Variables;
// In this code, I wrote both Static variable and Instance Variable
public class StaticVariable {
	public static void main(String[] args) {
		// Instance variable is a variable,
		// Declared inside the class and outside the method
		// And it's stored in heap memory and it have default values.

		StudentsDetails sd1 = new StudentsDetails();
		StudentsDetails sd2 = new StudentsDetails();

		sd1.StudentId = 101;
		sd1.StudentName = "Vinayaka";
		sd1.StudentDept = "ECE";
		sd1.year = 3;
		sd1.DisplayDetails();
		System.out.println(StudentsDetails.collegeName);

		System.out.println("--------------------------------------------");
		sd2.StudentId = 102;
		sd2.StudentName = "Varam";
		sd2.StudentDept = "CSE";
		sd2.year = 4;
		sd2.DisplayDetails();
		System.out.println(StudentsDetails.collegeName);

	}

	public static class StudentsDetails {
		int StudentId;
		String StudentName;
		String StudentDept;
		int year;
		
		//static variable, declare with a static keyword and we can call it with className.Variable name.
		//and without creating a object for static variable, we can call by className.VariableName.
		static String collegeName = "ABC college";

		public void DisplayDetails() {
			System.out.println("Student ID: " + StudentId);
			System.out.println("Student Name: " + StudentName);
			System.out.println("Student Department: " + StudentDept);
			System.out.println("Year of Studying: " + year);

		}
	}
}
