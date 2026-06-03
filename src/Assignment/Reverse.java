package Assignment;

import java.util.Arrays;

public class Reverse {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4};
		int reversedArray[] = new int[arr.length];
		
		for(int i = 0; i<arr.length; i++)
		{
			reversedArray[i] = arr[arr.length - i - 1];
		}
		
		System.out.println("The reversed array is: "+ Arrays.toString(reversedArray));
		

	}

}