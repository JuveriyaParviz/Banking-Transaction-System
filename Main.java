import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = Bank.getInstance();

        System.out.println("=============================");
        System.out.println("   Welcome to JavaBank!");
        System.out.println("=============================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. View Transaction History");
            System.out.println("6. View All Accounts");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    scanner.nextLine();
                    String name = scanner.nextLine();
                    System.out.print("Account type (SAVINGS/CURRENT): ");
                    String type = scanner.nextLine();
                    System.out.print("Initial deposit amount: Rs.");
                    double initialBalance = scanner.nextDouble();
                    try {
                        Account newAccount = AccountFactory.createAccount(type, name, initialBalance);
                        bank.addAccount(newAccount);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    String depAccNo = scanner.next();
                    System.out.print("Enter deposit amount: Rs.");
                    double depAmount = scanner.nextDouble();
                    try {
                        Account depAccount = bank.findAccount(depAccNo);
                        depAccount.deposit(depAmount);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    String witAccNo = scanner.next();
                    System.out.print("Enter withdrawal amount: Rs.");
                    double witAmount = scanner.nextDouble();
                    try {
                        Account witAccount = bank.findAccount(witAccNo);
                        witAccount.withdraw(witAmount);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter YOUR account number: ");
                    String fromAccNo = scanner.next();
                    System.out.print("Enter TARGET account number: ");
                    String toAccNo = scanner.next();
                    System.out.print("Enter transfer amount: Rs.");
                    double transferAmount = scanner.nextDouble();
                    try {
                        Account fromAccount = bank.findAccount(fromAccNo);
                        Account toAccount = bank.findAccount(toAccNo);
                        fromAccount.transfer(toAccount, transferAmount);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Enter account number: ");
                    String histAccNo = scanner.next();
                    try {
                        Account histAccount = bank.findAccount(histAccNo);
                        histAccount.printHistory();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 6:
                    bank.printAllAccounts();
                    break;

                case 7:
                    System.out.println("Thank you for using JavaBank. Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option! Please choose 1-7.");
            }
        }
    }
}