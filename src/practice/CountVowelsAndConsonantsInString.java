package practice;

public class CountVowelsAndConsonantsInString {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "I am Virat Kohli";
		int vowels = 0;
		int consonants = 0;
		
		input = input.toLowerCase();
		
		for(int i = 0; i < input.length(); i++)
		{
			char ch = input.charAt(i);
			
			if(ch >= 'a' && ch <= 'z') {
				if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowels++;
				}
				else {
					consonants++;
				}
			}
		}
		System.out.println("Original String: "+input);
		System.out.println("Vowels: "+vowels);
		System.out.println("Consonants: "+consonants);

	}

}
