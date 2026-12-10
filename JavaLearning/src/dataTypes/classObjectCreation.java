package dataTypes;

public class classObjectCreation {
	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.employeId = 101;
		e1.employeName = "Kumar Swamy";
		e1.employeSalary = 378850d;
		
		e1.displayEmployeDetails();
		
		System.out.println("------------------------------");
		
		Employee e2 = new Employee();
		e2.employeId = 102;
		e2.employeName = "Ramesh";
		e2.employeSalary = 450000d;

		e2.displayEmployeDetails();
		
		
	}
	public static class Employee {
		int employeId;
		String employeName;
		double employeSalary;
		
		public void displayEmployeDetails() {
			System.out.println("Employee Id: " + employeId);
			System.out.println("Employee Name: " + employeName);
			System.out.println("Employe Salary: " + employeSalary);
		}
	}
}
