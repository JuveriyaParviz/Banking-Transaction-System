import java.util.ArrayList;
import java.util.List;

public class Bank {
    
    // Singleton pattern - only one Bank instance exists
    private static Bank instance;
    private List<Account> accounts;
    private String bankName;

    // Private constructor - prevents direct instantiation
    private Bank() {
        this.bankName = "JavaBank";
        this.accounts = new ArrayList<>();
    }

    // Global access point
    public static Bank getInstance() {
        if (instance == null) {
            instance = new Bank();
        }
        return instance;
    }

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println(account.getAccountType() + " created successfully! Account No: " + account.getAccountNumber());
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        throw new IllegalArgumentException("Account not found: " + accountNumber);
    }

    public void printAllAccounts() {
        System.out.println("\n--- All Accounts in " + bankName + " ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (Account account : accounts) {
                System.out.println("Account No: " + account.getAccountNumber()
                        + " | Holder: " + account.getAccountHolder()
                        + " | Type: " + account.getAccountType()
                        + " | Balance: Rs." + account.getBalance());
            }
        }
    }

    public String getBankName() { return bankName; }
}