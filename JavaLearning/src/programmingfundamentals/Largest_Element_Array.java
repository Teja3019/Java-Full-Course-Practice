package programmingfundamentals;

public class Largest_Element_Array {
	public static void main(String[] args) {
		int[] Elements = {10, 30, 5, 2, 55, 1, 7};
		int Largest_Element = 0;
		for(int i = 0; i < Elements.length; i++) {
			if(Elements[i] > Largest_Element) {
				Largest_Element = Elements[i];
			}
		}
		System.out.println(Largest_Element);
	}
}
