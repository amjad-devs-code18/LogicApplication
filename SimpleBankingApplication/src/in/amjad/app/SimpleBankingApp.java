package in.amjad.app;

import java.util.Scanner;

import in.amjad.BankAccount;

public class SimpleBankingApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("👤 Enter account holder name: ");
        String name = scanner.nextLine();

        BankAccount account = new BankAccount(name);

        int choice;
        do {
            System.out.println("\n=== Banking Menu ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("❌ Please enter a valid number.");
                scanner.next(); // consume invalid input
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                }
                case 2 -> {
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                }
                case 3 -> account.checkBalance();
                case 4 -> System.out.println("👋 Thank you for banking with us.");
                default -> System.out.println("❌ Invalid option. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
