package prgms;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 10, a = 0, b = 	1;
		System.out.print("Fibonacci Series: ");
		for(int i = 0; i < n; i++) {
			
			int next = a + b;
			a = b;
			b = next;
			
			System.out.print(a +" ");
			
		}

	}

}
