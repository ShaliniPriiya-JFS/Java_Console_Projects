package com.lang.fundamentals;

public class VandeExpresss {
	String passengerName;
	int age;
	String source;
	String destination;
	int ticketAmount;
    static int totalTicketBought;
    static int totalAmount;
	static int price = 500;
	int n_tickets;
	
	static {
		System.out.println("welcome to vandhe bharat express thank you for choosing us");
	}
	
	void bookTicket() { 
		totalTicketBought = totalTicketBought + n_tickets;
		ticketAmount = n_tickets*price;
		totalAmount = totalTicketBought*price;
		System.out.println("total ticket bought:"+totalTicketBought );
		System.out.println("total amount:   "+totalAmount);
		System.out.println("ticket amount:   "+ticketAmount);
		System.out.println("no.of tickets:"+n_tickets);
		System.out.println("Ticket Booking was Succesfull");	
		
	}
	void displayBookingDetails() {
		System.out.println("name of the passenger is:  "+ passengerName);
		System.out.println("age of the passenger is:  "+age);
		System.out.println("source address:  "+source);
		System.out.println("destiation address:  "+destination);
		System.out.println("price of each ticket  :"+price);
	}
	
	public static void main(String[] args) {
		VandeExpresss v1 = new VandeExpresss();
		v1.passengerName = "shalini";
		v1.age = 20;
		v1.source = "nellore";
		v1.destination= "hyderabad";
		v1.n_tickets = 2;
		v1.displayBookingDetails();
		v1.bookTicket();
		
		System.out.println("*******************************************************");
		
		
		VandeExpresss v2 = new VandeExpresss();
		v2.passengerName = "Teena";
		v2.age = 21;
		v2.source = "nellore";
		v2.destination= "Banglore";
		v2.n_tickets=3;
		v2.displayBookingDetails();
		v2.bookTicket();
		System.out.println("*******************************************************");
		
	

	}

}
