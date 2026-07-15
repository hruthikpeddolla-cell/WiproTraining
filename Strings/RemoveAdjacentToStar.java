package Strings;

public class RemoveAdjacentToStar {
	public static void main(String [] args) {
		String s = args[0];
		boolean Star = false;
		
		for(int i = 0 ; i < s.length(); i++) {
			if(s.charAt(i) == '*') {
				System.out.println(s.substring(0,i-1)+s.substring(i+2,s.length()));
				Star = true;
			}
		}
		if(!Star) {
			System.out.println();
		}
	}
}
