// Exercise 15: String Reversal
// Objective: Manipulate strings.

import java.util.Scanner;

public class StringReversal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Method 1: Using StringBuilder
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed (StringBuilder): " + reversed);

        // Method 2: Using a loop
        String reversedLoop = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversedLoop += input.charAt(i);
        }
        System.out.println("Reversed (loop):          " + reversedLoop);
        scanner.close();
    }
}
