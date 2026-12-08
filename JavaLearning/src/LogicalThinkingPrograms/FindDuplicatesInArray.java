package LogicalThinkingPrograms;

public class FindDuplicatesInArray {
	public static void main(String[] args) {
		int[] array = {1, 2, 3, 3, 4, 5, 6, 6, 7, 8, 8};
		
		System.out.println("Duplicates in Array: ");
		for(int i = 0; i < array.length-1; i++) {
			for(int j = i+1; j < array.length; j++) {
				if(array[i] == array[j]) {
					System.out.println(array[j]);
				}
			}
		}
	}
}
