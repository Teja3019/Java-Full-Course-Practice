package LogicalThinkingPrograms;

public class CheckingAmstrongNum {
	public static void main(String[] args) {
		int num = 153;
		int temp = num;
		int sum = 0;
		int digits = 0;
		int n = num;
		while (n > 0) {
			digits++;
			n = n / 10;
		}
		n = num;
		while (n > 0) {
			int rem = n % 10;
			int power = 1;
			for (int i = 1; i <= digits; i++) {
				power *= rem;
			}
			sum += power;
			n = n / 10;
		}
		if (sum == temp) {
			System.out.println("Armstrong Number");
		} else {
			System.out.println("Not Armstrong Number");
		}
	}
}
