package dataTypes;

public class studentsDetails {
	int studentId;
	String studentName; 
	boolean admision;
	
	public void displayDetails() {
		System.out.println("Student Id: " +  studentId);
		System.out.println("Student Name: " + studentName);
		System.out.println("Admision done: " + admision);
	}
	public static void main(String[] args) {
		studentsDetails s1 = new studentsDetails();
		s1.studentId = 221201;
		s1.studentName = "Prasanth";
		s1.admision = true;
		s1.displayDetails();
		
		System.out.println("--------------------------------------------");
		
		studentsDetails s2 = new studentsDetails();
		s2.studentId = 221202;
		s2.studentName = "Arjun";
		s2.admision = false;
		s2.displayDetails();
	}
}
