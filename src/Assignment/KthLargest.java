package Assignment;

import java.util.Arrays;
import java.util.Scanner;

public class KthLargest {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the size of the array: ");
	int size = sc.nextInt();
	int arr[] = new int[size];
	
	System.out.println("Enter "+size+" elements for array: ");
	for(int i = 0; i<size; i++)
	{
		arr[i] = sc.nextInt();
	}
	
	System.out.println("Enter k value: ");
	int k = sc.nextInt();
	
	Arrays.sort(arr);
	
	if(k>0 && k<size)
	{
		int kth = arr[size - k];
		System.out.println("The Kth largest element is: "+kth);
	}
	
}
}
