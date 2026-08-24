package prgms;

public class PrintNumbersFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "Hello@111";
		
		StringBuilder numbers = new StringBuilder();
		
		for(int i= 0; i < input.length(); i++)
		{
			char ch = input.charAt(i);
			
			if(Character.isDigit(ch)) {
				numbers.append(ch);
			}
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Numbers in the string: "+numbers.toString());
	}

}
