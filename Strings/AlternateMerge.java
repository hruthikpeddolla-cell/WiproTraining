package Strings;

public class AlternateMerge {
	public static void main(String [] args) {
		String  s1 = args[0];
		String s2 = args[1];
		
		int n = Math.min(s1.length(), s2.length());
		StringBuffer sb = new StringBuffer();
		
		for(int i =0 ; i < n ; i++) {
			sb.append(s1.charAt(i));
			sb.append(s2.charAt(i));
			
		}
		
		if(s1.length() > n) {
			sb.append(s1, n, s1.length());
		}
		if(s2.length() > n) {
			sb.append(s2, n, s2.length());
		}
		
		System.out.println(sb.toString());
	}
}
