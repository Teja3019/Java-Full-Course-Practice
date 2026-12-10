package ConditionalStatements;

public class NestedIfATM {
	public static void main(String[] args) {
		double balance = 20000.00;
		double withdrawal = 5000.00;
		boolean cardValid = true;
		
		if(cardValid) {
			if(balance >= withdrawal) {
				balance -= withdrawal;
				System.out.println(withdrawal + " withdrawal successfully done");
				System.out.println("Remaning Account Balance: " + balance);
			} else {
				System.out.println("Insufficient Balance");
			}
		} else {
			System.out.println("Card Invalid");
		}
	}
}
