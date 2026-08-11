package com.lang.fundamentals;

public class Student {
	Integer student_Id;
	String student_Name;
	Character gender;
	String branch_Name;
	String college_Name;
	
	void student_Details() {
		System.out.println("student id is:"+student_Id);
		System.out.println("name of the student is :"+student_Name);
		System.out.println("gender of the student:"+gender);
		System.out.println("branch of the student:"+branch_Name);
		System.out.println("name of the college:"+college_Name);
		System.out.println("*****************************************");
	}
	

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.student_Id=100;
		s1.student_Name="priya";
		s1.gender='F';
		s1.branch_Name="ECE";
		s1.college_Name="P.B.R.VITS";
		s1.student_Details();
		
		Student s2 = new Student();
		s2.student_Id=101;
		s2.student_Name="shalini";
		s2.gender='F';
		s2.branch_Name="ECE";
		s2.college_Name="R.S.R.college of engineerig";
		s1.student_Details();
		
		

	}

}
