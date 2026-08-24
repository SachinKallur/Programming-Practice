package prgms;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountDuplicatesInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {1, 1, 2, 2, 3, 4, 5, 6, 6, 7, 8};
		
		Map<Integer, Integer> count = new LinkedHashMap<Integer, Integer>();
		for(int i : arr)
		{
			count.put(i, count.getOrDefault(i, 0) + 1);
		}
		
		for(Map.Entry<Integer, Integer> entry : count.entrySet())
		{
			if(entry.getValue() > 1)
			{
				System.out.println(entry.getKey()+" -> "+entry.getValue());
			}
		}
	}

}
