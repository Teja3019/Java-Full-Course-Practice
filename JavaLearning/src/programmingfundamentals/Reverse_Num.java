package programmingfundamentals;

public class Reverse_Num {

	public static void main(String[] args) {

		int num = 12345;
		int org = num;
		int Rev = 0;

		while (num > 0) {
			int digit = num % 10;
			Rev = Rev * 10 + digit;
			num = num / 10;
		}
		System.out.println(Rev);
	}
}