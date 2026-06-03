package DataStructures;

import java.util.ArrayList;

public class AL1 {
public static void main(String[] args) {
	ArrayList<Integer> arr1 = new ArrayList<Integer>();
	
	arr1.add(7); //default insertion at the end
	arr1.add(21);
	arr1.add(1,18); // insertion at the specified index
	
	ArrayList<Integer> arr2 = new ArrayList<Integer>();
	arr2.add(45);
	arr2.add(22);
	arr1.addAll(arr2); // insertion of one array into another array at its end
	arr1.addAll(0, arr2); // insertion of one array into another array at a specified index
	
	arr1.set(0, 69); // updation of array 
	arr1.remove(0); // removal of element at specified index
	arr1.remove(Integer.valueOf(45)); // removal of element of specified value
	
	}
}
