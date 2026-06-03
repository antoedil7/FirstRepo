package Assignment;

import java.util.Scanner;

public class DuplicateString {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a string: ");
	String str = sc.next();
	String s = "";
	for(int i =0; i < str.length(); i++)
	{
		char ch = str.charAt(i);
		if(s.indexOf(ch) == -1)
		{
			s = s + ch;
		}
	}
	System.out.println(s);
}
}