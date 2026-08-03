package com.java.intro;

public class Employee {
	int employeeId = 100;
	{
		employeeId++; 
	}
	static {
		System.out.println("Company: TCS is Loading...");
	}
	void employee1(){
		System.out.println("Setting default department: IT");
	}
	static void companyPolicy() {
		System.out.println("9 Hours work policy");
	}
	void joining() {
		System.out.println("Employee Joined with ID: " + employeeId);
	
	}
	
	public static void main(String[]args) {
		companyPolicy();
		Employee e1 = new Employee();
		e1.joining();
		Employee e2 =new Employee();
		e2.joining();
		
	}
		
}


