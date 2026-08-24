package prgms;

import java.util.LinkedHashMap;
import java.util.Map;

public class UniqueCharactersString {

	public static void main(String[] args) {
		
		String input = "skills";
		
		input = input.toLowerCase();
		
		char[] chars = input.toCharArray();
		
		Map<Character, Integer> count = new LinkedHashMap<Character, Integer>();
		for(char c : chars)
		{
			count.put(c, count.getOrDefault(c, 0) + 1);
		}
		
		System.out.println("Original String: " + input);
		System.out.println("Characters occurring only once: ");
		for(Map.Entry<Character, Integer> entry : count.entrySet())
		{
			if(entry.getValue() == 1)
			{
				System.out.print(entry.getKey() + "");
				
			}
		}
	}

}
