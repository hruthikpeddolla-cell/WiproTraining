package Arrays;

public class Exercise1 {
	public static void main(String [] args) {
		int [] arr = {5,3,2,1,4,10};
		
		System.out.println(sum(arr));
	}
	static int sum(int n[]) {
		int sum = 0 ;
		for(int i = 0 ; i<n.length ; i++) {
			sum = sum + n[i];
		}
		return sum;
	}
}
