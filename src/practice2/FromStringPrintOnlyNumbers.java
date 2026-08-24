package practice2;

public class FromStringPrintOnlyNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "Sachin@123";
		
		StringBuilder numbers = new StringBuilder();
		
		for(int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if(Character.isDigit(ch)) {
				numbers.append(ch);
			}
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Numbers from the STring: "+numbers);

	}

}
