package prgms;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 89, 89, 89, 89, 89, 89, 89 };

		// Initialize first and second largest
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;

		for (int num : numbers) {
			if (num > first) {
				second = first;
				first = num;
			} else if (num > second && num != first) {
				second = num;
			}
		}

		if (second == Integer.MIN_VALUE) {
			System.out.println("No second largest number found.");
		} else {
			System.out.println("Second largest number is: " + second);
		}

	}

}
