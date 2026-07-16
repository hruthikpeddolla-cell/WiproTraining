package Project2;

import java.util.Scanner;


public class VideoLauncher {

	public static void main(String[] args) {
		VideoStore vs = new VideoStore();
		Scanner sc = new Scanner(System.in);
		int n;
		do {
			System.out.println("MAIN MENU");
			System.out.println("=========");
			System.out.println("1. Add Videos");
			System.out.println("2. Check Out Video");
			System.out.println("3. Return Video");
			System.out.println("4. Receive Rating");
			System.out.println("5. List Inventory");
			System.out.println("6. Exit");
			System.out.println("Enter your choice (1..6):");
			
			
			
			n = sc.nextInt();
			
			switch(n) {
			case 1 :
				System.out.println("Enter the video name");
				String name = sc.next();
				vs.addVideo(name);
				System.out.println("The video is added successfully");
				break;
			case 2 :
				System.out.println("Enter the name of the vidoe you want to check out the :");
				String chechOutname = sc.next();
				vs.doCheckout(chechOutname);
				System.out.println("Video checked out successfully");
				break;
			case 3 :
				System.out.println("Enter the name of the video you want to return :");
				String returnName = sc.next();
				vs.doReturn(returnName);
				System.out.println("The video is returned successfully");
				break;
			case 4:
				System.out.println("Enter the name of the video you want to rate :");
				String videoName = sc.next();
				
				System.out.println("Enter the rating for movie:");
				int rating = sc.nextInt();
				
				vs.receiveRating(videoName, rating);
				
				System.out.println("The video is Rated successfully");
				break;
			case 5:
				vs.listInventory();
				break;
			case 6 :
				System.out.println("Exiting------ ! thankyou for using Application");
				break;
			default:
				System.out.println("please enter the valid input");
			}
		
		}while(n != 6);

	}

}
