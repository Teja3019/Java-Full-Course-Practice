package operaters;

public class TernaryOperator {
	public static void main(String[] args) {
		int age = 18;
		
		String eligibileORNot = age >= 18 ? "Yes, Eligible for vote" : "Not Eligible for Vote";
		System.out.println(eligibileORNot);
	}
}
