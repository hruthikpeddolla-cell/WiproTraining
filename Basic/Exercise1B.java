package Basic;

public class Exercise1B {
	public static void main(String [] args) {
		int a = Integer.parseInt(args[0])%10;
		int b = Integer.parseInt(args[1])%10;
		
		
		if(a == b) {
			System.out.print(true);
		}
		else {
			System.out.print(false);
		}
	}
}
