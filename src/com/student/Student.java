package com.student;

public class Student {
	String name;
	protected String department;
	int roll_no ;
	public int age;
	float CGPA;
	
	static String Collegename = "KIET";
	
	// parametric Constructor
	public Student(String name,String department,int roll_no,int age,float CGPA) {
		this.name = name;
		this.department = department;
		this.roll_no = roll_no;
		this.age = age;
		this.CGPA = CGPA;
	}
	// default Constructor
	public Student() {
		this.name = null;
		this.department = "ABES";
		this.roll_no = 0;
		this.age = 0;
		this.CGPA = 0.0f;
	}
	
	
	public void studying(int No_of_hours) {
		System.out.println("The Student " + name +" is studying for "+ No_of_hours);
	}
	public void readAndwrite() {
		System.out.println("The Student can read and write");
	}
	
	public void displayInfo() {
		System.out.println("Student name is "+name+ ",Age is "+age+",Roll_No is "+roll_no+",department is "+department+" And CGPA is "+CGPA);
	}
	public void search(String name,int roll_no) {
		System.out.println("The Student name is : "+name+" and rollno is : "+roll_no);
	}
	public static void main(String[] args) {
		Student student1 = new Student("Uday Gangwar","CSEAI",68,20,8.73f);
		Student student2 = new Student();
		student1.displayInfo();
		student2.displayInfo();
//		student2.name = "Uday Gangwar";
//		student2.age = 20;
//		student2.department = "B-Tech( CSEAI )";
//		student2.roll_no = 68;
//		student2.CGPA = 8.73f;
//		student2.displayInfo();
//		student2.studying(15);
//		student2.readAndwrite();
//		System.out.println("College Name is"+Student.Collegename);
//		System.out.println("College Name is"+student1.Collegename);
//		Student.Collegename = "ABES";
//		System.out.println("College Name is"+Student.Collegename);
//		System.out.println("College Name is"+student2.Collegename);
//		student1.department = "CSEAIML";
		student1.search("uday",19);

	}
	
	

}
