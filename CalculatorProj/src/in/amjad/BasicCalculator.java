package in.amjad;

import java.util.Scanner;

public class BasicCalculator {
	

    // Method for addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Method for subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Method for multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Method for division with zero check
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return Double.NaN; // Not a Number
        }
        return a / b;
    }




public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Take inputs from the user
    System.out.print("Enter first number: ");
    double num1 = scanner.nextDouble();

    System.out.print("Enter an operator (+, -, *, /): ");
    char operator = scanner.next().charAt(0);

    System.out.print("Enter second number: ");
    double num2 = scanner.nextDouble();

    double result = 0;
    boolean validOperation = true;

    // Perform selected operation
    switch (operator) {
        case '+':
            result = add(num1, num2);
            break;
        case '-':
            result = subtract(num1, num2);
            break;
        case '*':
            result = multiply(num1, num2);
            break;
        case '/':
            result = divide(num1, num2);
            break;
        default:
            System.out.println("Invalid operator!");
            validOperation = false;
    }

    // Display result if operation was valid
    if (validOperation) {
        System.out.println("Result: " + result);
    }

    scanner.close();
}
}

