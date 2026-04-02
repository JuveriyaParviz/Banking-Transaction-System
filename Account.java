import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<Transaction> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    // Deposit with synchronization - prevents race conditions
    public synchronized void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive!");
        }
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
        System.out.println("Deposited Rs." + amount + " | New Balance: Rs." + balance);
    }

    // Withdrawal with balance validation
    public synchronized void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive!");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance! Available: Rs." + balance);
        }
        balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAWAL", amount, balance));
        System.out.println("Withdrawn Rs." + amount + " | New Balance: Rs." + balance);
    }

    // Transfer to another account
    public synchronized void transfer(Account target, double amount) {
        this.withdraw(amount);
        target.deposit(amount);
        transactionHistory.add(new Transaction("TRANSFER", amount, balance));
        System.out.println("Transferred Rs." + amount + " to " + target.getAccountHolder());
    }

    // Print transaction history
    public void printHistory() {
        System.out.println("\n--- Transaction History for " + accountHolder + " ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println(t);
            }
        }
    }

    // Abstract method - polymorphism
    public abstract String getAccountType();

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
}