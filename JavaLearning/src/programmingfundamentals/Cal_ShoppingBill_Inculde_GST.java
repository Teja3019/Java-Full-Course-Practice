package programmingfundamentals;

public class Cal_ShoppingBill_Inculde_GST {
	public static void main(String[] args) {
		double ProductPrice = 1000;
		int Quantity = 3;
		double GST = 18;
		
		double totalPrice = ProductPrice * Quantity;
		double GSTAmount = (ProductPrice * Quantity) * GST/100;
		double FinalAmount = GSTAmount + totalPrice;
		
		System.out.println("Total Price: " + totalPrice);
		System.out.println("GST AMount: " + GSTAmount);
		System.out.println("Final Amount: " + FinalAmount);
		
		
	}
}
