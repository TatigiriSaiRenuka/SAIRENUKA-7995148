// Exercise 13: Recursive Fibonacci
// Objective: Implement recursion.

import java.util.Scanner;

public class RecursiveFibonacci {

    static long fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer n: ");
        int n = scanner.nextInt();

        System.out.println("Fibonacci(" + n + ") = " + fibonacci(n));

        System.out.print("\nFibonacci sequence up to F(" + n + "): ");
        for (int i = 0; i <= n; i++) {
            System.out.print(fibonacci(i) + (i < n ? ", " : "\n"));
        }
        scanner.close();
    }
}
