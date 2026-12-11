package com.randomnumber.minigame;
import java.util.Random;
import java.util.Scanner;


public class RandomNumberMiniGame {
	
	public static void main(String[] args) {
		
				try (Scanner sc = new Scanner(System.in)) {
					Random r = new Random();
					int x = r.nextInt(0, 10);
					int count=3;
					for (int i = 1; i <= 3; i++) {
						count--;
						System.out.println("enter a number to guess:");
						int n = sc.nextInt();

						if (x == n) {
							System.out.println("you won");
							break;
						} else if (i == 3) {
							System.out.println("better luck next time");
						}
						else {
							System.out.println(" you have "+ count + "chances");
						}

					}
				}

			}

}
