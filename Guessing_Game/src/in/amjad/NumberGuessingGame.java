package in.amjad;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;  // Generates number between 1 and 100
        int attempts = 5;
        boolean hasGuessedCorrectly = false;

        System.out.println("🎯 Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("You have " + attempts + " attempts to guess it.\n");

        for (int i = 1; i <= attempts; i++) {
            System.out.print("Attempt " + i + ": Enter your guess: ");

            int guess;
            try {
                guess = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid input! Please enter a valid number.\n");
                i--;  // Don't count invalid input as an attempt
                continue;
            }

            if (guess < 1 || guess > 100) {
                System.out.println("⚠️ Guess must be between 1 and 100.\n");
                i--;
                continue;
            }

            if (guess == secretNumber) {
                System.out.println("✅ Correct! You guessed the number in " + i + " attempt(s). 🎉");
                hasGuessedCorrectly = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("📉 Too low!\n");
            } else {
                System.out.println("📈 Too high!\n");
            }
        }

        if (!hasGuessedCorrectly) {
            System.out.println("❌ You've run out of attempts! The number was: " + secretNumber);
        }

        scanner.close();
    }
}

