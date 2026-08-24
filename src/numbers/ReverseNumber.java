package numbers;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number = 9901;
		int reversed = 0;
		
		for(int n = number; n != 0; n /= 10)
		{
			int digit = n % 10;
			reversed = reversed * 10 + digit;
		}
		
		System.out.println("Original Number: "+number);
		System.out.println("Reversed Number: "+reversed);

	}

}
