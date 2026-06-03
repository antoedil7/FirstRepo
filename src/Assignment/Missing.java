package Assignment;

import java.util.Scanner;

public class Missing {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the size of array: ");
	int size = sc.nextInt();
	int arr[] = new int[size];
	
	System.out.println("Enter "+size+" elements: ");
	for(int i=0; i<size; i++)
	{
		arr[i] = sc.nextInt();	
	}
	
	int actualSum = 0;
	for(int i = 0; i<size; i++)
	{
		actualSum += arr[i];
	}
	
	int n = arr[size-1];
	int expectedSum = 0;
	for(int i = 0; i<=n; i++)
	{
		expectedSum += i;
	}
	
	int missingValue = expectedSum - actualSum;
	System.out.println("The missing value in the series is: "+missingValue);
	
	
}
}
