package postAssessmentL01;
import java.util.Scanner;
public class Main {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		CustomerProfileManagement sys = new CustomerProfileManagement();
		System.out.println("MENU");
		System.out.println("1. Create Customer Profile");
		System.out.println("2. Display Customer Profile");
		System.out.println("3. Update Customer Profile");
		System.out.println("4. Delete Customer Profile");
		System.out.println("5. Exit");
		System.out.println("Enter choice: ");
		int choice = sc.nextInt();
		
		while(true)
		{
		switch(choice)
		{
		case 1:
		{
			sys.add();
			System.out.println("PROFILE CREATED SUCCESSFULLY");
		}
		case 2:
		{
			sys.view();
		}
		case 3:
		{
			sys.update();
			System.out.println("PROFILE UPDATED SUCCESSFULLY");
		}
		case 4:
		{
			sys.delete();
			System.out.println("PROFILE DELETED SUCCESSFULLY");
		}
		case 5:
		{
			sys.exit();
		}
			
		}
		}
	}
}