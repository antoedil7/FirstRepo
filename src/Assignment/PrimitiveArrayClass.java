package Assignment;

public class PrimitiveArrayClass {
	    public static void main(String[] args) {
	        // Array of integers (primitive type)
	        String[] numbers = new String[3];
	        numbers[0] = "ANTO";
	        numbers[1] = "EDIL";
	        

	        // Accessing elements
	        System.out.println("First element: " + numbers[0]);
	        System.out.println("Last element: " + numbers[numbers.length - 1]);

	        // Looping through array
	        System.out.print("Numbers: ");
	        for (String num : numbers) {
	            System.out.print(num + " ");
	        }
	    }
	}
