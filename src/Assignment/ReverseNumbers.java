package Assignment;

import java.util.ArrayList;
import java.util.Scanner;

public class ReverseNumbers {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	ArrayList<Integer> nums = new ArrayList<Integer>();
	System.out.println("Enter number of elements:");
	int n = sc.nextInt();
	System.out.println("Enter the elements:");
	for(int i=0; i<n; i++)
	{
		int num = sc.nextInt();
		nums.add(num);
	}
	System.out.println("The given ArrayList is: "+nums);
	
	ArrayList<Integer> revNums = new ArrayList<Integer>();
	for(int num:nums)
	{
		String str = Integer.toString(num);
		String revStr = new StringBuilder(str).reverse().toString();
		int revNum = Integer.parseInt(revStr);
		revNums.add(revNum);
	}
	
	System.out.println("The required ArrayList is: "+revNums);
	
	int largest = 0;
	int smallest = revNums.getFirst();
	
	for(int i=0; i<revNums.size(); i++)
	{
		if(revNums.get(i) > largest)
		{
			largest = revNums.get(i);
		}
		if(revNums.get(i) <= smallest)
		{
			smallest = revNums.get(i);
		}
	}
	System.out.println("Largest: "+largest);
	System.out.println("Smallest: "+smallest);
	
}

}
