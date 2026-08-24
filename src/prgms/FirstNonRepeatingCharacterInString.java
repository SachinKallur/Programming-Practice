package prgms;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "Skills";
		
		input = input.toLowerCase();
		char[] chars = input.toCharArray();
		
		Map<Character, Integer> count = new LinkedHashMap<Character, Integer>();
		
		for(char c : chars)
		{
			count.put(c, count.getOrDefault(c, 0) + 1);
		}
		
		System.out.println("Original String: "+input);
		for(Map.Entry<Character, Integer> entry : count.entrySet())
		{
			if(entry.getValue() == 1)
			{
				System.out.println("First Non repeating character is: "+entry.getKey());
				break;
			}
		}

	}

}
