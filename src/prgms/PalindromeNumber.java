package prgms;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num = 12321;
		int original = num;
		int reversed = 0;

		for (; num > 0; num /= 10) {
			int digit = num % 10;
			reversed = reversed * 10 + digit;
		}

		System.out.println("Original Number: " + original);
		System.out.println("Reversed Number: " + reversed);

		if (original == reversed) {
			System.out.println("The number is Palindrome");
		} else
			System.out.println("The number is NOT palindrome");
	}

}
