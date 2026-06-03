package dsAssessment;

import java.util.ArrayList;
import java.util.Scanner;

class Student {

	int id;
	String name;
	int age;
	String course;
	String grade;
	
	Student(int id, String name, int age, String course, String grade)
	{
		this.id = id;
		this.name = name;
		this.age = age;
		this.course = course;
		this.grade = grade;
	}
	
	void display()
	{
		System.out.println("Student ID: "+id);
		System.out.println("Student Name: "+name);
		System.out.println("Student Age: "+age);
		System.out.println("Student Course: "+course);
		System.out.println("Student Grade: "+grade);
	}
}

class StudentMngSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> students = new ArrayList<>();
		int choice;
		
		while(true) {
		System.out.println("==== STUDENT MANAGEMENT SYSTEM ====");
		System.out.println("1. Add Student Details");
		System.out.println("2. Display Student Details");
		System.out.println("3. Exit");
		
		System.out.print("Enter your choice: ");
		choice = sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.print("Enter student id:");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Enter student name:");
			String name = sc.nextLine();
			
			System.out.print("Enter student age:");
			int age = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Enter student course:");
			String course = sc.nextLine();
			
			System.out.print("Enter student grade:");
			String grade = sc.nextLine();
			
			Student s = new Student(id,name,age,course,grade);
			students.add(s);
			
			System.out.println("Student added successfully!");
			break;
			
		case 2:
			System.out.println("Enter student ID to display:");
			int displayID = sc.nextInt();
			
			for(Student student:students)
			{
				if(student.id == displayID)
				{
					System.out.println("The student details");
					student.display();
				}
			}
			break;
		
		case 3:
			System.out.println("Exiting program.");
			break;
			
		default:
			System.out.println("Invalid choice!");
			
		}
	}
}
}
		
		
	