package practice2;

public class BNI_Space_Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "Sa ch in Kallur";
		int count = 0;
		
		for(int i = 0; i < input.length(); i++)
		{
			char ch = input.charAt(i);
			
			if(ch == ' ') {
				count++;
			}
		}
		
		System.out.println(count);

	}

}
