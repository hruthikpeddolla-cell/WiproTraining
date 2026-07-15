package Arrays;

public class Exercise2 {
	public static void main(String [] args) {
		
		int [] arr = {1,2,3,4,2,3};
		
		System.out.println("Max value is :"+max(arr));
		System.out.println("Min value is:"+min(arr));
		
	}
	static int max(int n[]) {
		int max = n[0];
		for(int i = 0 ; i <= n.length-1 ; i++) {
			if(n[i] > max) {
				max = n[i];
			}
		}
		return max;
	}
	static int min(int n[]) {
		int min = n[0];
		for(int i = 0 ; i<= n.length-1 ; i++) {
			if(n[i] < min) {
				min = n[i];
			}
		}
		return min;
	}
}
