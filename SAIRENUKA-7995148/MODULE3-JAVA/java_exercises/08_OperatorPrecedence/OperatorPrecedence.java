// Exercise 8: Operator Precedence
// Objective: Explore how Java evaluates expressions.

public class OperatorPrecedence {
    public static void main(String[] args) {
        // Multiplication before addition
        int result1 = 10 + 5 * 2;
        System.out.println("10 + 5 * 2 = " + result1 + "  (multiplication first: 10 + 10 = 20)");

        // Parentheses override precedence
        int result2 = (10 + 5) * 2;
        System.out.println("(10 + 5) * 2 = " + result2 + "  (parentheses first: 15 * 2 = 30)");

        // Division and modulus before addition
        int result3 = 20 / 4 + 3 % 2;
        System.out.println("20 / 4 + 3 % 2 = " + result3 + "  (5 + 1 = 6)");

        // Mixed expression
        int result4 = 100 - 20 * 3 + 50 / 5;
        System.out.println("100 - 20 * 3 + 50 / 5 = " + result4 + "  (100 - 60 + 10 = 50)");

        // Unary minus
        int result5 = -3 + 8;
        System.out.println("-3 + 8 = " + result5);

        // Bitwise vs arithmetic
        int result6 = 2 + 3 * 4 - 1;
        System.out.println("2 + 3 * 4 - 1 = " + result6 + "  (2 + 12 - 1 = 13)");
    }
}
