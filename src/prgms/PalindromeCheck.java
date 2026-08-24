package prgms;

public class PalindromeCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 121, original = num, reversed = 0;
		
		while(num != 0) {
			reversed = reversed * 10 + num % 10;
			num /= 10;
		}
		
		if(original == reversed) {
			System.out.println(original+" is a palindrome");
		}
		else
			System.out.println(original+" is not a palindrome");

	}

}
