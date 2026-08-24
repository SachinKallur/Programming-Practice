package practice;

import java.util.LinkedHashSet;

public class RemoveDuplicatesInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "SACHINKALLUR";
		
		char[] chars = input.toCharArray();
		
		LinkedHashSet<Character> set = new LinkedHashSet<Character>();
		for(char c : chars)
		{
			set.add(c);
		}
		
		StringBuilder result = new StringBuilder();
		for(char c : set) {
			result.append(c);
		}
		
		System.out.println("Original String: "+input);
		System.out.println("String after removed duplicates: "+result.toString());

	}

}
