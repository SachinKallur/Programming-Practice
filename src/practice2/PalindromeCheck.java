package practice2;

public class PalindromeCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "RADAR";
		String reverse = "";

		for (int i = input.length() - 1; i >= 0; i--) {
			reverse = reverse + input.charAt(i);
		}

		System.out.println("Original String: " + input);
		System.out.println("Reversed String: " + reverse);

		if (input.equals(reverse)) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is NOT palindrome");
		}

	}

}
