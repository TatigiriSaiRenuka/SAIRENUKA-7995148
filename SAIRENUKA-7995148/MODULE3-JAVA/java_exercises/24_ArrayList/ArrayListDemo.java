// Exercise 24: ArrayList Example
// Objective: Use dynamic arrays.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Student Name Manager");
        System.out.println("Enter names (type 'done' to finish):");

        while (true) {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("done")) break;
            students.add(name);
            System.out.println("  Added: " + name);
        }

        if (students.isEmpty()) {
            System.out.println("No names were entered.");
        } else {
            System.out.println("\nAll student names:");
            for (int i = 0; i < students.size(); i++) {
                System.out.println((i + 1) + ". " + students.get(i));
            }
            Collections.sort(students);
            System.out.println("\nSorted alphabetically:");
            students.forEach(System.out::println);
        }
        scanner.close();
    }
}
