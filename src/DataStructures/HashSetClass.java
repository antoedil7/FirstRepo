package DataStructures;

import java.util.*;

public class HashSetClass {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        // Adding elements
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // duplicate (ignored)

        System.out.println("HashSet: " + set);

        // Size
        System.out.println("Size: " + set.size());

        // Contains
        System.out.println("Contains 20? " + set.contains(20));

        // Remove
        set.remove(20);
        System.out.println("After remove: " + set);

        // Iterator
        for(int num:set)
        {
        	System.out.print(num+" ");
        }

        // isEmpty
        System.out.println("\nIs empty? " + set.isEmpty());

        // Clear
        set.clear();
        System.out.println("After clear: " + set);
    }
}
