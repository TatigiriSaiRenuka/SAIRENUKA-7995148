// Exercise 9: Grade Calculator
// Objective: Use conditional statements to determine grades.

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter marks out of 100: ");
        int marks = scanner.nextInt();

        String grade;

        if (marks >= 90 && marks <= 100) {
            grade = "A";
        } else if (marks >= 80) {
            grade = "B";
        } else if (marks >= 70) {
            grade = "C";
        } else if (marks >= 60) {
            grade = "D";
        } else if (marks >= 0) {
            grade = "F";
        } else {
            System.out.println("Invalid marks entered.");
            scanner.close();
            return;
        }

        System.out.println("Marks: " + marks + " | Grade: " + grade);
        scanner.close();
    }
}
