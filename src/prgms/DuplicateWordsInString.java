package prgms;

import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicateWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "Java is great, and Java is powerful";
		
		String[] words = input.toLowerCase().split("[^a-z0-9]+");
		
		Map<String, Integer> count = new LinkedHashMap<String, Integer>();
		for(String s : words)
		{
			count.put(s, count.getOrDefault(s, 0) + 1);
		}
		
		System.out.println("Original String: "+input);
		for(Map.Entry<String, Integer> entry : count.entrySet())
		{
			if(entry.getValue() > 1) {
				System.out.println("Duplicate words in String are: "+entry.getKey());
			}
		}
	}

}
