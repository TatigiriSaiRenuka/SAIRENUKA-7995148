// Exercise 14: Array Sum and Average
// Objective: Work with arrays and perform calculations.

import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        double[] arr = new double[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = scanner.nextDouble();
        }

        double sum = 0;
        for (double val : arr) {
            sum += val;
        }
        double average = sum / n;

        System.out.println("\nSum:     " + sum);
        System.out.println("Average: " + average);
        scanner.close();
    }
}
