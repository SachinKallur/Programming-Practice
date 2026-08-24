package prgms;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicatesInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = {1,2,3,4,4,5,5,6,7,8};
		
		Set<Integer> seen = new HashSet<Integer>();
		Set<Integer> duplicates = new HashSet<Integer>();
		
		for(int num : numbers)
		{
			if(!seen.add(num)) {
				duplicates.add(num);
			}
		}
		
		if(duplicates.isEmpty()) {
			System.out.println("No duplicates found");
		} else {
			System.out.println("Duplicate elements: "+duplicates);
		}

	}

}
