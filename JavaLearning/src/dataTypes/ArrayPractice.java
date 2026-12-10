package dataTypes;

public class ArrayPractice {
	public static void main(String[] args) {
		int[] array = {1, 3, 5, 8, 2};
		
		System.out.println(array.length);
		
		for(int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
	}
}
