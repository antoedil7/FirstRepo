package oops;

class Bank
{
	Bank()
	{
		System.out.println("Bank Constructor");
	}
	
	Bank(String name)
	{
		System.out.println("Bank Loan given to: "+name);
	}
}

class SBI extends Bank
{
	SBI()
	{
		super(1);
		System.out.println("SBI Constructor");
	}
	
	SBI (String name)
	{
		super(name);
		System.out.println("SBI Loan given to: "+name);
	}
	
	
}

public class SuperConstructor {
public static void main(String[] args) {
	SBI obj = new SBI();
}
}
