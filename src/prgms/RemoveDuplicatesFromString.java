package prgms;

import java.util.LinkedHashSet;

public class RemoveDuplicatesFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String input = "programming";
//		
//		// Convert string to char array
//		char[] chars = input.toCharArray();
//		
//		// use LinkedHashSet to remove duplicates and maintain order
//		LinkedHashSet<Character> set = new LinkedHashSet<Character>();
//		for(char c : chars)
//		{
//			set.add(c);
//		}
//
//		// Build the result string
//		StringBuilder result = new StringBuilder();
//		for(char c : set)
//		{
//			result.append(c);
//		}
//		
//		System.out.println("Original String: "+input);
//		System.out.println("String after removing duplicates: "+result.toString());
		
		String input = "SACHINKALLUR";
		
		char[] chars = input.toCharArray();
		
		LinkedHashSet<Character> set = new LinkedHashSet<Character>();
		for(char c : chars)
		{
			set.add(c);
		}
		
		StringBuilder result = new StringBuilder();
		for(char c : set)
		{
			result.append(c);
		}
		
		System.out.println("Original String: "+input);
		System.out.println("String after removing duplicates: "+result.toString());
	}

}
