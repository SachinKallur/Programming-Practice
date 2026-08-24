package practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class UniqueCharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "Programming";
		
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
			if(entry.getValue() == 1)
			{
				System.out.println("Unique Characters in the above String: "+entry.getKey());
			}
		}

	}

}
