package practice;

public class SecondLargestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers = {1, 2, 3, 4, 5};
		
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		
		for(int num : numbers)
		{
			if(num > first)
			{
				second = first;
				first = num;
			}
			else if(num > second && num != first)
			{
				second = num;
			}
		}
		if(second == Integer.MIN_VALUE) {
			System.out.println("No second largest number found");
		}
		else {
			System.out.println("Second largest number is: "+second);
		}

	}

}
