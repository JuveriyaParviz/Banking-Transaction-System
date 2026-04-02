public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = 5000; // Rs.5000 overdraft allowed
    }

    @Override
    public synchronized void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive!");
        }
        if (amount > getBalance() + overdraftLimit) {
            throw new IllegalArgumentException("Exceeds overdraft limit! Max withdrawal: Rs." + (getBalance() + overdraftLimit));
        }
        super.withdraw(amount);
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}