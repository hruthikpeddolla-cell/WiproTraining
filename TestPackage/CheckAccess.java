package TestPackage;

import TestPackage.Foundation;

public class CheckAccess {
	public static void main(String [] args) {
		
		Foundation f = new Foundation();
		
		System.out.println(f.var2 = 1000);
		System.out.println(f.var3 = 1001);
		System.out.println(f.var4 = 1002);
	}
}
