// Exercise 38: Decompile a Class File
// Objective: Reverse engineer compiled Java bytecode.
//
// Steps:
//   1. Compile: javac DecompileExample.java
//   2. Use a decompiler such as:
//      - JD-GUI: open DecompileExample.class (GUI tool)
//      - CFR:    java -jar cfr.jar DecompileExample.class
//      - Fernflower (IntelliJ bundled): java -jar fernflower.jar DecompileExample.class .
//   3. Analyze the decompiled output and compare with this source.

public class DecompileExample {
    private final String message;

    public DecompileExample(String message) {
        this.message = message;
    }

    public void printMessage() {
        for (int i = 0; i < 3; i++) {
            System.out.println(i + ": " + message);
        }
    }

    public static int factorial(int n) {
        return (n <= 1) ? 1 : n * factorial(n - 1);
    }

    public static void main(String[] args) {
        DecompileExample obj = new DecompileExample("Decompile me!");
        obj.printMessage();
        System.out.println("5! = " + factorial(5));
    }
}
