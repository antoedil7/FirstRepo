package Assignment;

import java.util.Scanner;

public class SecondMax {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of array: ");
		int size = 0;
		size = sc.nextInt();
		int arr[] = new int[size];
		
		System.out.println("Enter "+size+" elements:");
		for(int i=0; i<size; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		int max = 0;
		int secondMax = 0;
		
		for(int num:arr)
		{
			if(num > max)
			{
				secondMax = max;
				max = num;
			}
			else if(num > secondMax && num != max)
			{
				secondMax = num;
			}
		}
		
		if(secondMax == 0)
		{
			System.out.println("No Second Max number has been found.");
		}
		else
		{
			System.out.println("The second max number is: "+secondMax);
		}
		
		
		
		
		
	}
}
