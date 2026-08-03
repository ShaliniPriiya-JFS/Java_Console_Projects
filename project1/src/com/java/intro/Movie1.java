package com.java.intro;

public class Movie1 {
	String movieName;
	int releaseYear;
	int ticketYear;

	public static void main(String[] args) {
		Movie1 m1 = new Movie1();
		m1.movieName = "Pushpa";
		m1.releaseYear = 2024;
		m1.ticketYear = 250;
		System.out.println("****************movie1****************");
		System.out.println("movie name:" + m1.movieName);
		System.out.println("releaseYear:" + m1.releaseYear);
		System.out.println("ticketYear:" + m1.ticketYear);
	}
}
