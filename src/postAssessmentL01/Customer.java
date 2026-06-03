package postAssessmentL01;

public class Customer extends Profile {
	
	String custId;
	public Customer(String name, long number, String address, long aadhar, String custId)
	{
		super(name, number, address, aadhar);
		this.custId = custId;
	}
	@Override
	void display() {
		System.out.println("CUSTOMER DETAILS");
		System.out.println("Customer Name: "+getName());
		System.out.println("Customer Contact Number: "+getNumber());
		System.out.println("Customer Address: "+getAddress());
		System.out.println("Customer AADHAR Number: "+getAadhar());
		System.out.println("Customer ID: "+custId);
	}
	
}


