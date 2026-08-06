package com.lang.fundamentals;

public class Salary {
	static String employee_Name = "John";
	static int monthly_Salary = 10000;
	int monthly_PF;
	int monthly_GST;
	int net_Monthly_Salary; 
	int annual_GST;
	int annual_PF;
	int annual_Net_Salary;
	
	void calMonthlyPf() {
		monthly_PF = monthly_Salary*2/100;
		System.out.println("Monthly pf of john is  :"+monthly_PF);		
	}
	void calMonthlygst() {
		monthly_GST = monthly_Salary*3/100;
		System.out.println("Monthly gst of john is  :"+ monthly_GST);
		
	}
	void calNetMonthlysal() {
		net_Monthly_Salary = monthly_Salary-monthly_GST-monthly_PF;
		System.out.println("net monthly sal of john is  :"+net_Monthly_Salary);
		
	}
	void calannualgst() {
		annual_GST = monthly_GST*12;
		System.out.println("annual gst of john is:  "+ 		annual_GST );
	}
	void calAnnualPf() {
		 annual_PF = monthly_PF*12;
		 System.out.println("annual f of john is:   "+ annual_PF);
	}
	void calAnnualNetSalary() {
		 annual_Net_Salary = net_Monthly_Salary*12;
		 System.out.println("annual net sa of john is:   "+ annual_Net_Salary);
	}
	void displayempDetails() {
		calMonthlyPf();
		calMonthlygst();
		calNetMonthlysal();
		calannualgst() ;
		calAnnualPf();
		calAnnualNetSalary();
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Salary s1 = new Salary();
		s1.displayempDetails();		

	}

}
