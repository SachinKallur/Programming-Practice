package javachallenge;

public class Four {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;
		int b = 20;
		System.out.println(a > b ? a++ : ++b);
		
		// ternary operator, if one side fails then other side will get executes
		// here 10 > 20 is false so left side got ignored only right side will be executed
		// ++b = 21

	}

}
