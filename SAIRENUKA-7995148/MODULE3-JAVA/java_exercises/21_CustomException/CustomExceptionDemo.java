// Exercise 21: Custom Exception
// Objective: Create and use custom exceptions.

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {

    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is invalid. Must be 18 or older.");
        }
        System.out.println("Age " + age + " is valid. Access granted!");
    }

    public static void main(String[] args) {
        int[] ages = {25, 15, 18, 10, 30};

        for (int age : ages) {
            try {
                validateAge(age);
            } catch (InvalidAgeException e) {
                System.out.println("InvalidAgeException caught: " + e.getMessage());
            }
        }
    }
}
