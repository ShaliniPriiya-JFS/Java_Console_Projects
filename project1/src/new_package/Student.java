package new_package;

public class Student {
	
	int studentId;
	String studentName;
	int englishMarks;
	int teluguMarks;
	int hindiMarks;
	int totalMarks;
	int percentage;
	static String collegeName = "Srichaitanya junior College";
	
	void calcTotal() {
		totalMarks = englishMarks + teluguMarks + hindiMarks;	
	}
	
	void calPercentage() {
		percentage = totalMarks / 3;
	}
	void display() {
		
		calcTotal();
		System.out.println("totalMarks: "+totalMarks);
		calPercentage();
		System.out.println("percentage: " + percentage);
		System.out.println("collegeName:  " + collegeName);
				
		
	}
	
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.studentId = 100;
		System.out.println("studentid: "+ s1.studentId);
		s1.studentName = "priya";
		System.out.println("studentName: "+ s1.studentName);
		s1.englishMarks=100;
		System.out.println("englishMarks: "+s1.englishMarks);
		s1.teluguMarks = 99;
		System.out.println("telugumarks: "+s1.teluguMarks);
		s1.hindiMarks = 99;
		System.out.println("hindimarks: "+s1.hindiMarks);
		s1.display();
		System.out.println("******************************************************");
		
		
		Student s2 = new Student();
		s2.studentId = 101;
		System.out.println("studentid: "+ s2.studentId);
		s2.studentName = "shalini";
		System.out.println("studentName: "+ s2.studentName);
		s2.englishMarks=100;
		System.out.println("englishMarks: "+s2.englishMarks);
		s2.teluguMarks =80;
		System.out.println("telugumarks: "+s2.teluguMarks);
		s2.hindiMarks = 90;
		System.out.println("hindimarks: "+s2.hindiMarks);
		s2.display();
		
	}

}
