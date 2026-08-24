package prgms;

public class PrintCharactersFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "Sachi@111";
		
		StringBuilder letters = new StringBuilder();
		
		for(int i = 0; i < input.length(); i++)
		{
			char ch = input.charAt(i);
			
			if(Character.isLetter(ch))
			{
				letters.append(ch);
			}
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Characters in String: "+letters.toString());

	}

}
