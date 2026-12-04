package programmingfundamentals;

public class Withdrwal {
	public static void main(String[] args) {
		int balance = 10000;
		int withdrawal = 2000;

		if (balance >= withdrawal) {
		    balance = balance - withdrawal;
		    System.out.println("Cash withdrawn: " + withdrawal);
		    System.out.println("Remaining balance: " + balance);
		} else {
		    System.out.println("Insufficient balance");
		}
	}
}
