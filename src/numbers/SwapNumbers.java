package numbers;

public class SwapNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 1;
		int b = 2;

		System.out.println("Before Swapping: a = " + a + " b = " + b);
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("After Swapping: a = " + a + " b = " + b);

	}

}
