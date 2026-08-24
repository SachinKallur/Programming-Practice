package prgms;

public class EvenNumbersInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		System.out.print("Even Numbers: ");
		for(int num : arr) {
			if(num % 2 == 0) {
				System.out.print(num + " ");
			}
		}

	}

}
