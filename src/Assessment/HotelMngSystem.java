package Assessment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Room
{
	private String roomId;
	private String customerName;
	private String checkInDate;
	private String checkOutDate;
	private double basePrice;
	
	public Room(String roomId, String customerName, String checkInDate, String checkOutDate, double basePrice)
	{
		this.setRoomId(roomId);
		this.setCustomerName(customerName);
		this.setCheckInDate(checkInDate);
		this.setCheckOutDate(checkOutDate);
		this.setBasePrice(basePrice);
	}
	
	abstract void calculatePrice();
	abstract void displayDetails();

	public double getBasePrice() {
		return basePrice;
	}
	public void setBasePrice(double basePrice) {
		this.basePrice = basePrice;
	}

	public String getRoomId() {
		return roomId;
	}
	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCheckInDate() {
		return checkInDate;
	}
	public void setCheckInDate(String checkInDate) {
		this.checkInDate = checkInDate;
	}

	public String getCheckOutDate() {
		return checkOutDate;
	}
	public void setCheckOutDate(String checkOutDate) {
		this.checkOutDate = checkOutDate;
	}
	
}

class StandardRoom extends Room
{
	private String bedType;
	public StandardRoom(String roomId, String customerName, String checkInDate, String checkOutDate, double basePrice, String bedType) {
		super(roomId, customerName, checkInDate, checkOutDate, basePrice);
		this.bedType = bedType;
	}

	@Override
	void calculatePrice() {
		double price = getBasePrice() + 100;
		System.out.println(price);
	}

	@Override
	void displayDetails() {
		System.out.println("STANDARD ROOM DETAILS");
		System.out.println("RoomId: "+getRoomId());
		System.out.println("Customer Name: "+getCustomerName());
		System.out.println("Check-In Date: "+getCheckInDate());
		System.out.println("Check-Out Date: "+getCheckOutDate());
		System.out.println("Base Price: "+getBasePrice());
		System.out.println("Bed Type: "+bedType);
	}
	
}

class DeluxeRoom extends Room
{
	private boolean hasMiniBar;

	public DeluxeRoom(String roomId, String customerName, String checkInDate, String checkOutDate, double basePrice, boolean hasMiniBar) {
		super(roomId, customerName, checkInDate, checkOutDate, basePrice);
		this.hasMiniBar = hasMiniBar;
	}

	@Override
	void calculatePrice() {
		double price = getBasePrice() + 500;
		System.out.println(price);
	}

	@Override
	void displayDetails() {
		System.out.println("DELUXE ROOM DETAILS");
		System.out.println("RoomId: "+getRoomId());
		System.out.println("Customer Name: "+getCustomerName());
		System.out.println("Check-In Date: "+getCheckInDate());
		System.out.println("Check-Out Date: "+getCheckOutDate());
		System.out.println("Base Price: "+getBasePrice());
		System.out.println("Mini Bar: "+hasMiniBar);
		
	}
	
}

class SuiteRoom extends Room
{
	private boolean hasJacuzzi;
	private String extraServices;

	public SuiteRoom(String roomId, String customerName, String checkInDate, String checkOutDate, double basePrice, boolean hasJacuzzi, String extraServices) {
		super(roomId, customerName, checkInDate, checkOutDate, basePrice);
		this.hasJacuzzi = hasJacuzzi;
		this.extraServices = extraServices;
	}

	@Override
	void calculatePrice() {
		double price = getBasePrice() + 1000;
		System.out.println(price);
	}

	@Override
	void displayDetails() {
		System.out.println("SUITE ROOM DETAILS");
		System.out.println("RoomId: "+getRoomId());
		System.out.println("Customer Name: "+getCustomerName());
		System.out.println("Check-In Date: "+getCheckInDate());
		System.out.println("Check-Out Date: "+getCheckOutDate());
		System.out.println("Base Price: "+getBasePrice());
		System.out.println("Jaccuzi: " + hasJacuzzi);
		System.out.println("Extra Services: "+extraServices);
	}
	
}

public class HotelMngSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Room> rooms = new ArrayList<>();
		int choice;
		
		while(true) {
		System.out.println("==== HOTEL MANAGEMENT SYSTEM ====");
		System.out.println("1. Add Standard Room Booking Details");
		System.out.println("2. Add Deluxe Room Booking Details");
		System.out.println("3. Add Suite Room Booking Details");
		System.out.println("4. Display Booking Details");
		System.out.println("5. Exit");
		
		System.out.print("Enter your choice: ");
		choice = sc.nextInt();
		
		switch(choice)
		{
		case 1:

            System.out.print("Enter Room ID: ");
            String id = sc.next();

            System.out.print("Customer Name: ");
            String name = sc.next();

            System.out.print("Check-In Date: ");
            String in = sc.next();

            System.out.print("Check-Out Date: ");
            String out = sc.next();

            System.out.print("Base Price: ");
            double price = sc.nextDouble();
            
            System.out.print("Bed Type: ");
            boolean bed = sc.nextBoolean();
            
            rooms.add(new StandardRoom(id,name,in,out,price,bed));

			
			System.out.println("New Room Details added successfully!");
			break;
			
		case 2:
			DeluxeRoom room2 = new DeluxeRoom (String roomId, String customerName, String checkInDate, String checkOutDate, double basePrice);
			rooms.add(room2);
			System.out.println("New Room Details added successfully!");
			break;
			
		case 3:
			SuiteRoom room3 = new SuiteRoom (String roomId, String customerName, String checkInDate, String checkOutDate, double basePrice);
		    rooms.add(room3);
		    System.out.println("New Room Details added successfully!");
			break;
		    
		case 4:
			/*System.out.println("All number of bookings made: "+rooms.size());*/
			for(Room r:rooms)
			{
				r.displayDetails();
			}
			
			break;
		
		case 5:
			System.out.println("Exiting program.");
			break;
			
		default:
			System.out.println("Invalid choice!");
		}
		
	}
	
}
}

