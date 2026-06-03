package postAssessmentL01;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class CustomerProfileManagement {

	static Scanner sc = new Scanner(System.in);
	static List<Profile> profiles = new LinkedList<>();
	
	void add()
	{
		sc.nextLine();
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		System.out.println("Enter Contact Number: ");
		long number = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter address: ");
		String address = sc.nextLine();
		System.out.println("Enter AADHAR Number: ");
		long aadhar = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter ID: ");
		String custId = sc.nextLine();
		sc.nextLine();
		
		Customer profile = new Customer(name, number, address, aadhar,custId);
		profiles.add(profile);
		
	}
	
	void view()
	{
		if(profiles.size() == 0)
		{
			System.out.println("No profiles are there to display!");
		}
		for(Profile p:profiles)
		{
			p.display();
		}
	}
	
	void update()
	{
		System.out.println("Enter Name: ");
		String custName = sc.nextLine();
		for(Profile s:profiles)
		{
			if (s.getName() == custName)
			{
				System.out.println("New contact number: ");
				long num = sc.nextLong();
				sc.nextLine();
				System.out.println("New address: ");
				String addr = sc.nextLine();
				sc.nextLine();
				
				s.setNumber(num);
				s.setAddress(addr);
	            
				System.out.println("UPDATED SUCCESSFULLY!");
			}
		}
	}
	
	void delete()
	{
		System.out.println("Enter Name: ");
		String custName = sc.nextLine();
		for(Profile n:profiles)
		{
			if(n.getName() == custName)
			{
				profiles.remove(n);
			}
			System.out.println("DELETED SUCCESSFULLY!");
		}
	}
	
	void exit()
	{
		System.out.println("EXITING FROM PROGRAM");
	}
}
