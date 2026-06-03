// Exercise 27: Lambda Expressions
// Objective: Use functional programming features.

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LambdaDemo {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Banana", "Apple", "Mango", "Cherry", "Date", "Fig");

        System.out.println("Original list:          " + fruits);

        // Sort alphabetically using lambda
        Collections.sort(fruits, (a, b) -> a.compareTo(b));
        System.out.println("Sorted alphabetically:  " + fruits);

        // Sort by length using lambda
        fruits.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("Sorted by length:       " + fruits);

        // Sort reverse alphabetically
        fruits.sort(Comparator.reverseOrder());
        System.out.println("Sorted reverse alpha:   " + fruits);

        // Using forEach with lambda
        System.out.println("\nAll fruits (uppercase):");
        fruits.forEach(f -> System.out.println("  " + f.toUpperCase()));
    }
}
