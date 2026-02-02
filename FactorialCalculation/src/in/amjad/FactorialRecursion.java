package in.amjad; // Correct package declaration (with semicolon)

import java.util.Scanner; // ✅ Missing import for Scanner

public class FactorialRecursion {

    // Recursive method to calculate factorial
    public static long factorial(int n) {
        if (n == 0) {
            return 1;  // Base case
        } else {
            return n * factorial(n - 1);  // Recursive step
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int number;

        try {
            number = Integer.parseInt(scanner.nextLine());

            if (number < 0) {
                System.out.println("❌ Factorial is not defined for negative numbers.");
            } else {
                long result = factorial(number);
                System.out.println("✅ Factorial of " + number + " is: " + result);
            }

        } catch (NumberFormatException e) {
            System.out.println("⚠️ Invalid input! Please enter a valid integer.");
        }

        scanner.close();
    }
}
