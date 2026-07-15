package Basic;

public class Exercise6 {
	public static void main(String [] args) {
		int age = Integer.parseInt(args[1]);
		String gender = args[0];
		
		if(gender.equals("Female")) {
			if(age>=1 && age <= 58) {
				System.out.println("The Percentage of intrest is 8.2%");
			}
			else if(age >= 59 && age <= 100) {
				System.out.println("The Percentage of intrest is 9.2%");
			}
		}
		else if(gender.equals("Male")){
			if(age>=1 && age <= 58) {
				System.out.println("The Percentage of intrest is 8.4%");
			}
			else if(age >= 59 && age <= 100) {
				System.out.println("The Percentage of intrest is 10.5%");
			}
		}
		else {
			System.out.println("Invalid input");
		}
	}
}
