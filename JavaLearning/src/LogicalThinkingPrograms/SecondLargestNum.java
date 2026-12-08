package LogicalThinkingPrograms;
import java.util.Arrays;

public class SecondLargestNum {
	public static void main(String[] args) {
		int[] array = { 1, 3, 5, 8, 2 };
		
		// Finding Second Largest number without sorting;
		
//		int max = Integer.MIN_VALUE;
//		int secondMax = Integer.MIN_VALUE;
//		for (int i = 0; i < array.length; i++) {
//			if (array[i] > max) {
//				secondMax = max;
//				max = array[i];
//			} else if (array[i] > secondMax && array[i] != max) {
//				secondMax = array[i];
//			}
//		}
//		System.out.println(secondMax);
		
		// Finding Second largest number using Sorting method;
		
		Arrays.sort(array);
		System.out.println(array[array.length-2]);
	}
}