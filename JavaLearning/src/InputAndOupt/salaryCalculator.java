package InputAndOupt;
import java.util.Scanner;

public class salaryCalculator {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employe Name: ");
		String employeName = sc.nextLine();
		System.out.print("Enter Basic Salary: ");
		double basicSalary = sc.nextDouble();
		System.out.print("Enter HRA: ");
		double HRA = sc.nextDouble();
		System.out.print("Enter DA: ");
		double DA = sc.nextDouble();
		
		double totalSalary = basicSalary + HRA + DA;
		
		System.out.println("Employe Name: " + employeName);
		System.out.println("Employe Basic Salary: " + basicSalary);
		System.out.println("Employe HRA: " + HRA);
		System.out.println("Employe DA: " + DA);
		
		sc.close();
	}
}
