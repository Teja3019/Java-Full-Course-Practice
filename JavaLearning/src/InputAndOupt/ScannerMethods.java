package InputAndOupt;
import java.util.Scanner;

public class ScannerMethods {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Your Name: ");
		String name = sc.nextLine();
		System.out.print("Enter Your Age: ");
		int age = sc.nextInt();
		System.out.print("Enter your Height: ");
		float height = sc.nextFloat();
		System.out.print("Enter your salary: ");
		double salary = sc.nextDouble();
		
		System.out.println("Welcome, " + name);
		System.out.println(age);
		System.out.println(height);
		System.out.println(salary);
	}
}
