package Assignment7;

import java.util.Random;

public class TestCompartment {

	public static void main(String[] args) {
		Compartment f = new FirstClass();
		Compartment lu = new Luggage();
		Compartment G = new General();
		Compartment l = new Ladies();
		
		
		Compartment [] com = new Compartment[10];
		
		for(int i = 0 ; i < com.length;  i++) {
			Random r = new Random();
			
			int n = r.nextInt(4) + 1;
			
			switch(n) {
			case 1 : 
				System.out.println(f.notice());
				break;
			case 2 :
				System.out.println(l.notice());
				break;
			case 3:
				System.out.println(G.notice());
				break;
			case 4:
				System.out.println(lu.notice());
			}
		}
	}

}
