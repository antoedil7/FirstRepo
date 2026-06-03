package DataStructures;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueClass {
public static void main(String[] args) {
	Queue<Integer> myq = new PriorityQueue<Integer>();
	myq.add(3);
	myq.add(7);
	myq.add(5);
	System.out.println(myq);
	System.out.println(myq.poll());
	System.out.println(myq.poll());
	System.out.println(myq.poll());
	
	Queue<Integer> myq2 = new PriorityQueue<Integer>(Collections.reverseOrder());
	myq2.add(3);
	myq2.add(7);
	myq2.add(5);
	System.out.println(myq2);
	System.out.println(myq2.poll());
	System.out.println(myq2.poll());
	System.out.println(myq2.poll());
}
}