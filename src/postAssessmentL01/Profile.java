package postAssessmentL01;

abstract class Profile {
	
	private String name;
	private long number;
	private String address;
	private long aadhar;

	public Profile(String name, long number, String address, long aadhar)
	{
		this.setName(name);
		this.setNumber(number);
		this.setAddress(address);
		this.setAadhar(aadhar);
	}
	
	abstract void display();

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getNumber() {
		return number;
	}

	public void setNumber(long number) {
		this.number = number;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getAadhar() {
		return aadhar;
	}

	public void setAadhar(long aadhar) {
		this.aadhar = aadhar;
	}
	
}
