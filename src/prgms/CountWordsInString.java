package prgms;

public class CountWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "I am Sachin Kallur";
		
		String[] words = input.trim().split(" ");
		
		int wordCount = words.length;
		
		System.out.println("Original String: "+input);
		System.out.println("Number of words: "+wordCount);

	}

}
