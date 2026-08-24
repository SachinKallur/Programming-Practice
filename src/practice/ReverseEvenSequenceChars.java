package practice;

public class ReverseEvenSequenceChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "we are here to rule";
		
		// output - ew era ereh ot elur -> "e ea ee o eu"
		
		StringBuilder result = new StringBuilder();
		
		// split into words
		String[] words = input.split(" ");
		
		for(String word : words)
		{
			String reversed = new StringBuilder(word).reverse().toString();
			
			for(int i = 0; i < reversed.length(); i += 2)
			{
				result.append(reversed.charAt(i));
			}
			
			result.append(" ");
		}
		
		System.out.println(result.toString().trim());

	}

}
