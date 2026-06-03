package Assignment;
import java.util.ArrayList;
import java.util.Scanner;

public class ReverseNumbers2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> nums = new ArrayList<Integer>();
		System.out.print("Enter number of elements:");
		int n = sc.nextInt();
		System.out.println("Enter the elements:");
		for(int i=0; i<n; i++)
		{
			int num = sc.nextInt();
			nums.add(num);
		}
		System.out.println("The array elements: "+nums);
		
		ArrayList<Integer> revNums = new ArrayList<Integer>();
		for(int num:nums)
		{
			String numStr = Integer.toString(num);
			char arr[] = numStr.toCharArray();
			int len = arr.length;
			int i = 0; int j = len-1;
			while(i < j)
			{
				char temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i+=1;
				j-=1;
			}
			String numString = new String(arr);
			int numInt = Integer.parseInt(numString);
			revNums.add(numInt);
		}
		System.out.println("The reversed array: "+revNums);
		

	}

}

