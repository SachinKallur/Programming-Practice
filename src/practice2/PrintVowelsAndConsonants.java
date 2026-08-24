package practice2;

public class PrintVowelsAndConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "programming";
		input = input.toLowerCase();
		
		StringBuilder vowels = new StringBuilder();
		StringBuilder consonants = new StringBuilder();
		
		for(int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if(ch >= 'a' && ch <= 'z') {
				if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowels.append(ch).append(" ");
				}
				else {
					consonants.append(ch).append(" ");
				}
			}
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Vowels: "+vowels);
		System.out.println("Consonants: "+consonants);

	}

}
