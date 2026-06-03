package Assignment;

import java.util.Scanner;

public class Palindrome {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a string: ");
    String str = sc.next();
    
    int left = 0;
    int right = str.length() - 1;
    boolean isPalindrome = true;
    while(left<right)
    {
    	if(str.charAt(left) != str.charAt(right))
    	{
    		isPalindrome = false;
    		break;
    	}
    	left +=1;
    	right -=1;
    }
    System.out.println(isPalindrome);
}
}