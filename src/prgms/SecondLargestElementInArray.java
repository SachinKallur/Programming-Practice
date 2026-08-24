package prgms;

public class SecondLargestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {12, 13, 14, 15, 16};
		
		if(arr.length < 2)
		{
			System.out.println("Array must have atleast two elements");
			return;
		}
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int num : arr)
		{
			if(num > largest)
			{
				secondLargest = largest;
				largest = num;
			}
			else if(num > secondLargest && num != largest)
			{
				secondLargest = num;
			}
		}
		
		if(secondLargest == Integer.MIN_VALUE)
		{
			System.out.println("No Second largest element found all are equal");
		}
		else {
			System.out.println("Second largest element is: "+secondLargest);
		}

	}

}
