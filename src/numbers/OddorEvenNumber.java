package numbers;

import java.util.Scanner;

public class OddorEvenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter any number: ");
		int number = scan.nextInt();

		if (number % 2 == 0) {
			System.out.println(number + " is EVEN");
		} else {
			System.out.println(number + " is ODD");
		}

	}

}
