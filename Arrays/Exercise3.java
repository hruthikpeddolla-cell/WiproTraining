package Arrays;

public class Exercise3 {
	public static void main(String [] args) {
		int [] arr = {1,2,3,4,9,10};
		boolean isFound = false;
		int num = 10;
		
		for (int i = 0; i<arr.length ; i++) {
			if(arr[i] == num) {
				isFound = true;
				System.out.println(i);
				break;
			}
		}
		if(!isFound) {
			System.out.println("-1");
		}
	}
}
