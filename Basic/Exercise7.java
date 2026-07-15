package Basic;

public class Exercise7 {
	public static void main(String [] args) {
		
		char ch = 'A' ;
		
		if(Character.isUpperCase(ch)) {
			System.out.println(Character.toLowerCase(ch));
		}
		else if(Character.isLowerCase(ch)) {
			System.out.println(Character.toUpperCase(ch));
		}
		else {
			System.out.println("Special Character");
		}
	}
}
