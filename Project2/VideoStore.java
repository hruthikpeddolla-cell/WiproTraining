package Project2;

public class VideoStore {
	
	Video [] store = new Video[100];
	int count = 0 ;
	
	void addVideo(String name) {
		store[count] = new Video(name);
		count++ ;
	}
	
	void doCheckout(String name) {
		for(int i = 0; i<count ; i++) {
			if(store[i].getName().equals(name)) {
				store[i].doCheckout();
				break;
			}
		}
	}
	
	void doReturn(String name) {
		for(int i = 0; i<count ; i++) {
			if(store[i].getName().equals(name)) {
				store[i].doReturn();
				break;
			}
		}
	}
	
	void receiveRating(String name,int rating) {
		for(int i = 0; i<count ; i++) {
			if(store[i] != null && store[i].getName().equals(name)) {
				store[i].receiveRating(rating);
				break;
			}
		}
	}
	void listInventory() {
		System.out.println("VideoName\tCheckoutStatus\tRating");
		for(int i = 0; i < count; i++) {
		    String status = store[i].getCheckout() ? "Checked Out" : "Available";
		    System.out.println(store[i].getName() + "\t" + status + "\t" + store[i].getRating());
		}
	}
	
}

