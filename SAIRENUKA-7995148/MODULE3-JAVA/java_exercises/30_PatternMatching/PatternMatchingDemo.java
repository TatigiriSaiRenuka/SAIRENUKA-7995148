// Exercise 30: Pattern Matching for switch (Java 21)
// Objective: Simplify conditional logic with pattern matching.

public class PatternMatchingDemo {

    static String describeObject(Object obj) {
        return switch (obj) {
            case Integer i -> "Integer with value: " + i + (i > 0 ? " (positive)" : i < 0 ? " (negative)" : " (zero)");
            case Double d  -> "Double with value: " + d;
            case String s  -> "String of length " + s.length() + ": \"" + s + "\"";
            case int[] arr -> "int array with " + arr.length + " elements";
            case null      -> "null value";
            default        -> "Unknown type: " + obj.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        Object[] objects = {
            42,
            -7,
            3.14,
            "Hello, Java 21!",
            new int[]{1, 2, 3},
            null,
            true,
            'X'
        };

        System.out.println("Pattern Matching for switch (Java 21):\n");
        for (Object obj : objects) {
            System.out.println(describeObject(obj));
        }
    }
}
