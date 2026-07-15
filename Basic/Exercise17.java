package Basic;
import java.util.Scanner;

public class Exercise17 {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :");
		int num = sc.nextInt();
		int sum = 0;
		int num1 = num ;
		
		while(num > 0) {
			int rem = num % 10 ;
			sum = sum*10 + rem;
			num /= 10;
		}
		if(num1 == sum) {
			System.out.println("It is a Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
		sc.close();
	}
}
