package LogicalThinkingPrograms;

public class ReverseString {
	public static void main(String[] args) {
		String name = "Java Programing";
		String OrginalString = name;
		String ReversedString = "";
		
		for(int i = name.length()-1; i >= 0; i--) {
			ReversedString += name.charAt(i); 
		}
		System.out.println("Original String: " + OrginalString);
		System.out.println("Reversed String: " + ReversedString);
	} 
}
