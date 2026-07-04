// This program validates user input and throws a custom exception for invalid age values.
import java.util.Scanner;

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

public class InputValidation {
    public static void validateAge(String input) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException("Age cannot be empty.");
        }

        int age;
        try {
            age = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Age must be a number.");
        }

        if (age < 0 || age > 120) {
            throw new InvalidInputException("Age must be between 0 and 120.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        String input = scanner.nextLine();

        try {
            validateAge(input);
            System.out.println("Valid age entered.");
        } catch (InvalidInputException e) {
            System.out.println("Input error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
