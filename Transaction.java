import java.time.LocalDateTime;

public class Transaction {
    private String type;        // "DEPOSIT", "WITHDRAWAL", "TRANSFER"
    private double amount;
    private double balanceAfter;
    private LocalDateTime timestamp;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: Rs.%.2f | Balance: Rs.%.2f",
                timestamp.toLocalDate(), type, amount, balanceAfter);
    }
}