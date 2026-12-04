package programmingfundamentals;

public class Largest_Num_In_Digit {
	public static void main(String[] args) {
		int digit = 45321;
		int Largest_Element = 0;
		while(digit > 0) {
			int num = digit % 10;
			if(num > Largest_Element) {
				Largest_Element = num;
			}
			digit = digit/10;
		}
		System.out.println(Largest_Element);
	}
}
