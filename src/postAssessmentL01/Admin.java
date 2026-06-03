package postAssessmentL01;

public class Admin extends Profile {

	String adminId;
	public Admin(String name, long number, String address, long aadhar, String adminId) {
		super(name, number, address, aadhar);
		this.adminId = adminId;
	}
	@Override
	void display() {
		System.out.println("ADMIN DETAILS");
		System.out.println("Admin Name: "+getName());
		System.out.println("Admin ID: "+adminId);
		System.out.println("Admin Address: "+getAddress());
		System.out.println("Admin Contact Number: "+getNumber());
		System.out.println("Admin AADHAR Number: "+getAadhar());
		
	}
	
}