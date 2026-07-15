package Basic;

public class Exercise4 {
	public static void main(String [] args) {
		char ch = 'z';
		char ch1 = 's';
		
		int ascii = (int)ch;
		int asci = (int)ch1;
		
		if(ascii < asci) {
			System.out.print(ch+"," +ch1);
		}
		else {
			System.out.println(ch1 + "," +ch);
		}
	}
}
