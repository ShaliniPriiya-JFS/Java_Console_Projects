package com.java.intro;

public class Demo6 {
	static int a;
	{
		a++;
	}
	public static void main (String[]args) {
		Demo6 d1 = new Demo6();
		Demo6 d2 = new Demo6(); 
		System.out.println(a);
		
	}

}
