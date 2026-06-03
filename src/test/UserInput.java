package test;

import java.util.Scanner;

public class UserInput {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	int sid = 0;
	String name = "";
	Student std[] = new Student[3];
	
	System.out.println("Enter Student Data: ");
	for(int x = 0; x<std.length; x++)
	{
		Student s = new Student();
		System.out.println("ID & Name: ");
		sid = sc.nextInt(); //reading an integer
		name = sc.next(); //reading a string
		s.set(sid,name);
		std[x] = s;	
	}
	for(int i = 0; i<std.length; i++)
	{
		std[i].print();
	}
	
}
}
