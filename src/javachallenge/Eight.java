package javachallenge;

public class Eight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int marks = 72;
		String grade = "";

		if (marks >= 90) {
			grade = "A+";
		} else if (marks >= 75) {
			grade = "A";
		} else if (marks >= 60) {
			grade = "B";
		} else {
			grade = "C";
		}

		System.out.println(grade);

	}

}
