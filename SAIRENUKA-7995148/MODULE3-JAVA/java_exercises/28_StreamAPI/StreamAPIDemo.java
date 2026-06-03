// Exercise 28: Stream API
// Objective: Process collections using streams.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                                               11, 12, 13, 14, 15, 20, 25, 30);

        System.out.println("Original list: " + numbers);

        // Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers:  " + evenNumbers);

        // Filter and transform: even numbers squared
        List<Integer> evenSquared = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("Even squared:  " + evenSquared);

        // Sum using reduce
        int sum = numbers.stream().reduce(0, Integer::sum);
        System.out.println("Sum of all:    " + sum);

        // Count of odd numbers
        long oddCount = numbers.stream().filter(n -> n % 2 != 0).count();
        System.out.println("Count of odds: " + oddCount);

        // Max and Min
        numbers.stream().max(Integer::compareTo).ifPresent(m -> System.out.println("Max: " + m));
        numbers.stream().min(Integer::compareTo).ifPresent(m -> System.out.println("Min: " + m));
    }
}
