package prgms;

public class ReverseStringAndPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "ABBA";
		String reversed = "";

		for (int i = input.length() - 1; i >= 0; i--) {
			reversed += input.charAt(i); // this step is same as reversed = reversed + input.chartAt(i)
		}

		// When you use + between a String and a char, Java converts the char to a
		// string and then concatenates them.

		System.out.println("Original String: " + input);
		System.out.println("Reversed String: " + reversed);

		if (input.equals(reversed)) {
			System.out.println("The string is a palindrome");
		} else
			System.out.println("The string is NOT a palindrome");

	}

}
