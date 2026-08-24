package numbers;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter any Number: ");
		int n = scan.nextInt();

		int original = n;
		int arm = 0;

		while (n > 0) {
			int a = n % 10;
			arm = arm + a * a * a * a;
			n /= 10;
		}

		if (arm == original) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not Armstrong number");
		}

	}

}
