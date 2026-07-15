package Basic;

public class Exercise13 {
	public static void main(String [] args ) {
		int st = 10;
		int end = 99;
		
		for (int i = st ; i <= end ; i++) {
			boolean isPrime = true ;
			
			for(int j = st ; j <=Math.sqrt(i) ; j++) {
				if(i % j == 0) {
					isPrime = false;
					break;
				}
			}
			if(isPrime) {
				System.out.print(i+" ");
			}
		}
	}
}
