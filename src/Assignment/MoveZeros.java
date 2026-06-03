package Assignment;

import java.util.Arrays;
import java.util.Scanner;

public class MoveZeros {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the size of the array: ");
	int size = sc.nextInt();
	int arr[] = new int[size];
	
	System.out.println("Enter "+size+" elements: ");
	for(int i = 0; i<size; i++)
	{
		arr[i] = sc.nextInt();	
	}
	
	int pos = 0;
	for(int i=0; i<size; i++)
	{
		if(arr[i] != 0)
		{
			arr[pos] = arr[i];
			pos += 1;
		}
	}
	
	for(int i = pos; i<size; i++)
	{
		arr[i] = 0;
	}
	
	System.out.println("The required array is: "+Arrays.toString(arr));
	
	}
}
