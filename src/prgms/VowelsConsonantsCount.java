package prgms;

public class VowelsConsonantsCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "I am Sachin Kallur";
		
		input = input.toLowerCase();
		
		int vowels = 0;
		int consonants = 0;
		
		for(int i = 0; i < input.length(); i++)
		{
			char ch = input.charAt(i);
			
			if(ch >= 'a' && ch <= 'z')
			{
				if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
				{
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
