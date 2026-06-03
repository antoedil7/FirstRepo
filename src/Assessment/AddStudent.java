package Assessment;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class AddStudent {
public static <E> void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter Student ID:");
	int sid = sc.nextInt();
	System.out.print("Enter Student Name:");
	String sname = sc.next();
	System.out.print("Enter Age: ");
	int sage = sc.nextInt();
	System.out.print("Enter Course: ");
	String scourse = sc.next();
	System.out.print("Enter Grade:  ");
	String sgrade = sc.next();
	System.out.println("Student added successfully!");
	ArrayList<String> student = new ArrayList<>();
	student.add(sname);
	student.add(sgrade);
	student.add(scourse);
	student.add(sname);
	
	
	ArrayList<E> studentDetails = new ArrayList<E>();
	studentDetails.addAll(sid,(Collection<? extends E>) student);
	
	LinkedHashSet<Integer> students = new LinkedHashSet<>();
	students.add(sid);
	
	
	
	
}
}
