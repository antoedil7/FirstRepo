package test;

class Employee
{
	int empNo;
	String empName;
	int empAge;
	
	void set()
	{
		empNo = 7;
		empName = "Anto";
		empAge = 21;
	}
	
	void display()
	{
		System.out.println("The employee number is: "+empNo);
		System.out.println("The employee name is: "+empName);
		System.out.println("The employee age is: "+empAge);
	}
}
public class Example {
	public static void main(String[] args) 
	{
		Employee objName = new Employee();
		objName.set();
		objName.display();
	}
	

}
