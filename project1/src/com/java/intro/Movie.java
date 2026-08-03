package com.java.intro;

public class Movie {
	// Declaring instance variables
	String movieName;
	int releasedYear;
	double ticketPrice;

	public static void main(String[] args) {
		// creating object1
		Movie m1 = new Movie();
		m1.movieName = "Dhurandhar2";
		m1.releasedYear = 2026;
		m1.ticketPrice = 500.00;
		// creating object2
		Movie m2 = new Movie();
		m2.movieName = "Pushpa2";
		m2.releasedYear = 2024;
		m2.ticketPrice = 350.00;
		// creating object3
		Movie m3 = new Movie();
		m3.movieName = "Nenu Local";
		m3.releasedYear = 2018;
		m3.ticketPrice = 250.00;
		// printing object1 details
		System.out.println("Movie1 Details");
		System.out.println("movieName : " + m1.movieName);
		System.out.println("releasedYear : " + m1.releasedYear);
		System.out.println("ticketPrice : " + m1.releasedYear);
		System.out.println("*****************************************************");
		// printing object2 details
		System.out.println("Movie2 Details");
		System.out.println("Movie Name : " + m2.movieName);
		System.out.println("releasedYear : " + m2.releasedYear);
		System.out.println("ticketPrice : " + m2.releasedYear);
		System.out.println("*****************************************************");
		// printing object3 details
		System.out.println("Movie3 Details");
		System.out.println("Movie Name : " + m3.movieName);
		System.out.println("releasedYear : " + m3.releasedYear);
		System.out.println("ticketPrice : " + m3.releasedYear);
		System.out.println("*****************************************************");
	}

}
