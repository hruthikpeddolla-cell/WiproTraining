package Strings;

public class RepeatStr {
	public static void main(String [] args) {
		String str = args[0];
		int len = str.length();
		str = str.substring(0,2);
		
		System.out.println(str.repeat(len));
	}
}
