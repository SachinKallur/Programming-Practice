package javachallenge;

public class Nine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int salary = 48000;
		int experience = 4;
		String level = "";
		
		if(salary > 60000 && experience >= 5)
			level = "Senior";
		else if(salary >= 50000 && experience >= 3)
			level = "Mid-Level";
		else if(salary >= 40000 && experience >= 2)
			level = "Junior";
		else
			level = "Intern";
		
		System.out.println(level);

	}

}
