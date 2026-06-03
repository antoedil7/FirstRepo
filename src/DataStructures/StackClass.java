package DataStructures;

import java.util.Stack;

public class StackClass {
public static void main(String[] args) {
	Stack<String> stack = new Stack<String>();
	
	stack.push("Kapil");
	stack.push("Sachin");
	stack.push("Dhoni");
	
	System.out.println(stack);
	System.out.println(stack.peek());
	System.out.println(stack.isEmpty());
	System.out.println(stack.pop());
	System.out.println(stack);
	System.out.println(stack.peek());
	
	Stack<Integer> stack2 = new Stack<Integer>();
	System.out.println(stack2.pop());
}
}
