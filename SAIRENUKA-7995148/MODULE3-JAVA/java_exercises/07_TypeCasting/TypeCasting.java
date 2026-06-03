// Exercise 7: Type Casting Example
// Objective: Practice type casting between different data types.

public class TypeCasting {
    public static void main(String[] args) {
        // double to int (explicit/narrowing cast)
        double myDouble = 9.78;
        int myInt = (int) myDouble;
        System.out.println("Original double: " + myDouble);
        System.out.println("After casting to int: " + myInt);

        System.out.println();

        // int to double (implicit/widening cast)
        int anotherInt = 100;
        double anotherDouble = anotherInt;
        System.out.println("Original int: " + anotherInt);
        System.out.println("After casting to double: " + anotherDouble);

        System.out.println();

        // char to int
        char letter = 'A';
        int asciiValue = letter;
        System.out.println("Char '" + letter + "' has ASCII value: " + asciiValue);

        // int to char
        int code = 66;
        char charFromInt = (char) code;
        System.out.println("ASCII " + code + " corresponds to char: " + charFromInt);
    }
}
