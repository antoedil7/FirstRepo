package test;

class Student
{
	int sid;
	String name;
	
	void set(int sid, String name)
	{
		this.sid = sid;
		this.name= name;
	}
	
	void print()
	{
		System.out.println("ID: "+sid);
		System.out.println("Name: "+name);
	}
}

public class ObjectArray {
public static void main(String[] args) {
	
	Student std[] = new Student[3];
	Student s1 = new Student();
	s1.set(7, "Anto");
	Student s2 = new Student();
	s2.set(21, "Edil");
	
	std[0] = s1;
	std[1] = s2;
	
	for(int i = 0; i<std.length; i++)
	{
		std[i].print();
	}
}
}
