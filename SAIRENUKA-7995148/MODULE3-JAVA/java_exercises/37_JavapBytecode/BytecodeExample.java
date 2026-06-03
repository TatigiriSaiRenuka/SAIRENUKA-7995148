// Exercise 37: Using javap to Inspect Bytecode
// Objective: Explore compiled .class files.
//
// Instructions:
//   1. Compile:  javac BytecodeExample.java
//   2. Inspect:  javap BytecodeExample
//   3. Verbose:  javap -c BytecodeExample
//   4. Full:     javap -verbose BytecodeExample

public class BytecodeExample {
    private int counter = 0;

    public int add(int a, int b) {
        return a + b;
    }

    public void increment() {
        counter++;
    }

    public String greet(String name) {
        return "Hello, " + name + "!";
    }

    public static void main(String[] args) {
        BytecodeExample example = new BytecodeExample();
        System.out.println(example.add(3, 7));
        example.increment();
        System.out.println(example.greet("World"));
        System.out.println("Counter: " + example.counter);
    }
}
