package practice2;

public class FromStringPrintOnlyCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "Sachi@123";
		
		StringBuilder characters = new StringBuilder();
		
		for(int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if(Character.isLetter(ch)) {
				
				characters.append(ch);
			}
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Letters from the string: "+characters);

	}

}
