package new_package;

public class MovieTicket {
	static String theatreName="S2";
	int ticketId;
	String movieName;
	int stores;
	int seatNumber;
	boolean booked;
	
	void bookTicket() {
		booked = true;
		System.out.println("ticket is booked");
		
	} 
	void cancelTicket() {
		booked = false;
		System.out.println("ticket is canceled");
		
	}
	void displayTicketDetails() {
		System.out.println("Theatre name:"+theatreName);
		System.out.println("ticket id is :"+ticketId);
		System.out.println("no.of stores :"+stores);
		System.out.println("movie name:"+movieName);
		System.out.println("seatNumber is :"+seatNumber);	
		
	}
	static {
		theatreName = "rainsquare";
		System.out.println("theatreName is changed as"+ theatreName);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 MovieTicket m1 = new MovieTicket();
		 m1.ticketId = 100;
		 m1.movieName = "pusphpa1";
		 m1.stores = 10;
		 m1.seatNumber = 2;
		 m1.displayTicketDetails();
		 m1.bookTicket();
		 System.out.println("********************************************************");
		
		 
		 
		 
		 MovieTicket m2 = new MovieTicket();
		 m2.ticketId = 110;
		 m2.movieName = "pusphpa2";
		 m2.stores = 7;
		 m2.seatNumber = 12; 
		 m2.displayTicketDetails();
		 m2.cancelTicket();
		 
		 System.out.println("********************************************************");

	}

}
