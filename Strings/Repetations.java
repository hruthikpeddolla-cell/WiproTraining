package Strings;

public class Repetations {
	public static void main(String [] args) {

		String s = args[0];
		int n = Integer.parseInt(args[1]);

		String last = s.substring(s.length() - n);

		for (int i = 0; i < n; i++) {
		    System.out.print(last);
		}
		       
	}
}
