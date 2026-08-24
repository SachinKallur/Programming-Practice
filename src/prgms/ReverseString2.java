package prgms;

public class ReverseString2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// input = I am working in Infosys
		// output = Infosys in working am I
		
		String input = "I am working in Infosys";
		String output = "";
		
		String[] words = input.split(" ");
		
		for(int i=words.length-1; i>=0; i--)
		{
			output += words[i] + " ";
		}
		
		System.out.println("Original String: "+input);
		System.out.println("Reversed String: "+output);

	}

}
