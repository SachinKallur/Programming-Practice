package practice;

public class CharacterIndexPrint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Automation Test Engineer";
		
		String str1 = str.replace(" ", "");
		
		for(int i = 0; i < str1.length(); i++)
		{
			System.out.println("Index "+i+":"+str1.charAt(i));
		}

	}

}
