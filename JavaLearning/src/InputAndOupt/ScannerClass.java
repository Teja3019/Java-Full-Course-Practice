package InputAndOupt;

import java.util.Scanner; //Importing object from library

public class ScannerClass {
	public static void main(String[] args) {
		// Scanner class is predefined class

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your name:");

		String name = sc.nextLine();

		System.out.println("Welcome " + name);
	}
}
