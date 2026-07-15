package Strings;

public class ConcatinateStr {
	public static void main(String [] args) {
		String s1 = args[0];
		String s2 = args[1];
		
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		
		if(s1.charAt(s1.length()-1) == s2.charAt(0)) {
			System.out.println(s1 + s2.substring(1));
		}
		else {
			System.out.println(s1 + s2);
		}
	}
}
