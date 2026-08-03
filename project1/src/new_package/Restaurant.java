package new_package;

public class Restaurant {
	
	static String restaurantName; 
	int tableNumber ;
	int seats;
	boolean reserved;
   
	static{
		restaurantName = "MuraliKrishna Restuarent";
	}
	static {
		System.out.println(restaurantName);
	}
	void reserveTabe() {
		reserved = true;
		System.out.println("table reserved");
		
	}
	void cancelReservation() {
		reserved = false;
		System.out.println("table canceled");
	}
	void displayTableDetails(){
		System.out.println("table Number:"+ tableNumber);
		System.out.println("n0.of seats:" +seats);
	}
	void changeRestaurantName()	{
		restaurantName = "swarna restaurants";
		System.out.println("restaurant name changed as: "+restaurantName);
	}
	
	
	public static void main(String[] args) {
		Restaurant r1 = new Restaurant();
		r1.tableNumber = 100;
		r1.seats = 50;
		r1.displayTableDetails();
		r1.reserveTabe();
		System.out.println("***********************************");
		Restaurant r2 = new Restaurant();
		r2.tableNumber = 101;
		r2.seats = 20;
		r2.displayTableDetails();
		r2.reserveTabe();
		r2.cancelReservation();
		r2.changeRestaurantName();
		
		
	}

}
