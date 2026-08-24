package prgms;

import java.util.Scanner;

public class UpperCaseToLower {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String with Upper case letter: ");
		String input = sc.nextLine();
		
		String lowercase = input.toLowerCase();
		
		System.out.println("Lowercase version: "+ lowercase);
		
		sc.close();
	}

}
