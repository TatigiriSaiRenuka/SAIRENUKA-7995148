// Exercise 25: HashMap Example
// Objective: Use key-value pairs.

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> studentMap = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        // Pre-populate with some data
        studentMap.put(101, "Alice");
        studentMap.put(102, "Bob");
        studentMap.put(103, "Charlie");
        studentMap.put(104, "Diana");

        System.out.println("Existing students:");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("  ID: " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.print("\nAdd a new student - Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        studentMap.put(id, name);
        System.out.println("Added: ID=" + id + ", Name=" + name);

        System.out.print("\nEnter student ID to look up: ");
        int searchId = scanner.nextInt();
        if (studentMap.containsKey(searchId)) {
            System.out.println("Found: " + studentMap.get(searchId));
        } else {
            System.out.println("No student with ID " + searchId + " found.");
        }
        scanner.close();
    }
}
