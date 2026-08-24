package prgms;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterOccurrencesString {

	public static void main(String[] args) {

//		String input = "Programming";
//
//		// Convert it to lower case so that case doesn't matter
//		input = input.toLowerCase();
//
//		// Convert string to char array so that it would be easy to iterate
//		char[] chars = input.toCharArray();
//
//		// Use LinkedHashMap to maintain order and store counts in key value pair
//		Map<Character, Integer> charCount = new LinkedHashMap<Character, Integer>();
//
//		for (char c : chars) {
//			charCount.put(c, charCount.getOrDefault(c, 0) + 1);
//		}
//
//		// Display Results
//		System.out.println("Original String: " + input);
//		System.out.println("Character occurrences:");
//		for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
//				System.out.println(entry.getKey() + " -> " + entry.getValue());
//		}
		
		String input = "SACHINkallur20-12-2025";
		
		input = input.toLowerCase();
		
		char[] chars = input.toCharArray();
		
		Map<Character, Integer> count = new LinkedHashMap<Character, Integer>();
		for(char c : chars)
		{
			count.put(c, count.getOrDefault(c, 0)+1);
		}
		
		System.out.println("Original String: "+input);
		for(Map.Entry<Character, Integer> entry : count.entrySet())
		{
			System.out.println(entry.getKey()+" -> "+entry.getValue());
		}

	}

}
