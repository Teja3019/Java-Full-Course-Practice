package LogicalThinkingPrograms;

public class Palindrome {
	public static void main(String[] args) {
		String name = "Welcome";
		String rev = "";
		
		for(int i = name.length()-1; i >= 0; i--) {
			rev += name.charAt(i);
		}
		if(name.equals(rev)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not a Palindrome");
		}
	}
}
