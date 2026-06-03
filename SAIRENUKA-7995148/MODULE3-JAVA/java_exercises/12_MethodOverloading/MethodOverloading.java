// Exercise 12: Method Overloading
// Objective: Understand method overloading in Java.

public class MethodOverloading {

    // Add two integers
    static int add(int a, int b) {
        return a + b;
    }

    // Add two doubles
    static double add(double a, double b) {
        return a + b;
    }

    // Add three integers
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println("add(5, 10)         = " + add(5, 10));
        System.out.println("add(3.5, 2.7)      = " + add(3.5, 2.7));
        System.out.println("add(1, 2, 3)       = " + add(1, 2, 3));
    }
}
