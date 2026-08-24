package practice;

public class FromStringPrintOnlyCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "SACHIN1234";
		
		StringBuilder letters = new StringBuilder();
		
		for(int i = 0; i < input.length(); i++)
		{
			char ch = input.charAt(i);
			
			if(Character.isLetter(ch)) {
				letters.append(ch);
			}
		}
		System.out.println("Original String: "+input);
		System.out.println("Letters from the string: "+letters.toString());

	}

}
