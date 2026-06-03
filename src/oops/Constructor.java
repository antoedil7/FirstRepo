package oops;

class Animal
{
	Animal()
	{
		this("Lion");
		System.out.println("From Constructor 1");
	}
	Animal(String a) // Constructor Overloading
	{
		this("Doggy",22);//Constructor Chaining
		System.out.println("From Constructor 2: "+a);
	}
	Animal(String name, int weight)
	{
		System.out.println("From Contructor 3: " + name +" having weight of " + weight + " kg");
	}
	
}
public class Constructor {
	public static void main(String[] args) {
		Animal obj = new Animal();
	}
}
