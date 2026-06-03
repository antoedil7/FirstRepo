package Assessment;

import java.util.Scanner;

public class StudentMenu {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Student Management System");
	
	String add = "1. Add Student";
	String view = "2. View All Students";
	String search = "3. Search Student By ID";
	String update = "4. Update Student";
	String delete = "5. Delete Student";
	String exit = "6. Exit";
	
	System.out.println(add);
	System.out.println(view);
	System.out.println(search);
	System.out.println(update);
	System.out.println(delete);
	System.out.println(exit);
	System.out.print("Select your choice: ");
	int input = sc.nextInt();
	if(input != 1 && input != 2 && input != 3 && input != 4 && input != 4 && input != 5 && input != 6) 
	{
		System.out.println("Ivalid Choice! Try Again.");
	}
	
	
}
}
