package Assignment;

class Student{
	int id;
	String name;
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	void display()
	{
		System.out.println("Id: "+id+", Name: "+name);
	}
}

public class ObjectArrayClass {
	public static void main(String[] args) {
		Student students[] = new Student[3];
		
		students[0] = new Student(7, "Edil");
		students[1] = new Student(21, "Antowyn");
		
		System.out.println("Student Details");
		for(Student s : students)
		{
			s.display();
		}
	}
}
