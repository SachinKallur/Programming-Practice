package javachallenge;

public class Ten {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int day = 3;
		String result = "";
		
		switch (day) {
			case 1:
			case 2:
				result = "working day";
				break;
			case 3:
				result = "Mid week";
			case 4:
				result = "Almost weekend";
				break;
			default:
				result = "Weekend";
		}
		
		System.out.println(result);

	}

}
