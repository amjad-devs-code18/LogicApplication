package in.amjad;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder) {
        this.accountHolder = accountHolder;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposit successful. Current balance: ₹" + balance);
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("❌ Insufficient funds. Current balance: ₹" + balance);
        } else {
            balance -= amount;
            System.out.println("✅ Withdrawal successful. Current balance: ₹" + balance);
        }
    }

    public void checkBalance() {
        System.out.println("💰 Current balance: ₹" + balance);
    }
}

