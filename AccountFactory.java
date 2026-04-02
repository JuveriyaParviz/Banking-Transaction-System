public class AccountFactory {
    
    private static int accountCounter = 1000;

    public static Account createAccount(String type, String accountHolder, double initialBalance) {
        String accountNumber = "ACC" + (++accountCounter);
        
        switch (type.toUpperCase()) {
            case "SAVINGS":
                System.out.println("Creating Savings Account for " + accountHolder);
                return new SavingsAccount(accountNumber, accountHolder, initialBalance);
            case "CURRENT":
                System.out.println("Creating Current Account for " + accountHolder);
                return new CurrentAccount(accountNumber, accountHolder, initialBalance);
            default:
                throw new IllegalArgumentException("Invalid account type! Choose SAVINGS or CURRENT.");
        }
    }
}