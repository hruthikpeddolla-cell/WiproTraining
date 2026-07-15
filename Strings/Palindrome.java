package Strings;

public class Palindrome {
	public static void main(String [] args) {
		String str = args[0].toLowerCase();
		StringBuffer sbr = new StringBuffer(str);
		
		sbr.reverse();
		
		if(str.equals(sbr.toString().toLowerCase())) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
	}
}

