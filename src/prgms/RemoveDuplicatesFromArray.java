package prgms;

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1 ,1, 2, 2, 3, 4, 5};
		
		List<Integer> numbers = Arrays.asList(1 ,1, 2, 2, 3, 4, 5);
		
		numbers.stream().distinct().sorted().forEach(s -> System.out.println(s));
				
	}

}
