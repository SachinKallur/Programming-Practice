package prgms;

public class HighestIntegerInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {12, 13, 14, 15, 16};
		
		if(arr.length == 0)
		{
			System.out.println("Array is emepty");
			return;
		}
		
		int max = arr[0];
		
		for(int num : arr)
		{
			if(num > max)
			{
				max = num;
			}
		}
		
		System.out.println("The Highest element in the array is: "+max);
	}

}
