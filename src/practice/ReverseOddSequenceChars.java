package practice;

public class ReverseOddSequenceChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Observations
		For each word:

		Reverse the word
		From the reversed word, pick only EVEN-position characters (1-based indexing)
		(i.e., index 1, 3, 5… in 0-based indexing)*/
		
		String input = "we are here to rule";
		//output - ew era ereh ot elur ->  "w r rh t lr"
		StringBuilder result = new StringBuilder();
		
		// Split into words
		String[] words = input.split(" ");
		
		for(String word : words)
		{
			// Reverse the word
			String reversed = new StringBuilder(word).reverse().toString();
			
			// pick only ODD position characters (1 - based) 1 , 3, 5, ....
			for(int i = 1; i < reversed.length(); i += 2)
			{
				result.append(reversed.charAt(i));
			}
			
			//space between words
			result.append(" ");
		}
		
		// print result without trailing space
		System.out.println(result.toString().trim());

	}

}
