package practice2;

public class ReverseOnlyWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "I am Sachin Kallur";
		String output = "";
		
		String[] words = input.split(" ");
		
		for(int i = words.length - 1; i >= 0; i--)
		{
			output = output + words[i] + " ";
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Reversed String: "+output);

	}

}
