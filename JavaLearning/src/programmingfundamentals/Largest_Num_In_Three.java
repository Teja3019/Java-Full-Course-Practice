package programmingfundamentals;

public class Largest_Num_In_Three {
	public static void main(String[] args) {
		int a = 10;
		int b = 15;
		int c = 33;
		
		if(a > b && a > c) {
			System.out.println(a + " is Lagrest Element");
		} else if(b > a && b > c) {
			System.out.println(b + " is Largest Element");
		}else {
			System.out.println(c + " is largest Element");
		}
	}
}
