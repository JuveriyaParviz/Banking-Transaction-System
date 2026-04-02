# Banking Transaction System 🏦

A Java-based multi-account banking system built to demonstrate core software engineering principles including Object-Oriented Programming, Multithreading, and Design Patterns.

## Features
- Create Savings and Current accounts
- Deposit, Withdraw and Transfer operations
- Concurrent transaction handling with thread safety
- Complete transaction history tracking
- Overdraft protection for Current accounts
- Balance validation and exception handling

## Design Patterns Used
- **Factory Pattern** — AccountFactory creates Savings/Current accounts dynamically
- **Singleton Pattern** — Single Bank instance manages all accounts centrally

## OOP Concepts Demonstrated
- **Encapsulation** — All account fields are private with controlled access
- **Inheritance** — SavingsAccount and CurrentAccount extend abstract Account class
- **Polymorphism** — getAccountType() overridden in each account type
- **Abstraction** — Abstract Account class defines the blueprint

## Multithreading
- `synchronized` methods prevent race conditions during concurrent transactions
- Ensures data consistency when multiple transactions happen simultaneously

## Technologies
- Java
- OOP, Multithreading, Design Patterns, Exception Handling

## Project Structure
```
BankingSystem/
├── Account.java          # Abstract base class
├── SavingsAccount.java   # Extends Account - 4% interest
├── CurrentAccount.java   # Extends Account - overdraft support
├── AccountFactory.java   # Factory pattern for account creation
├── Bank.java             # Singleton pattern - central management
├── Transaction.java      # Transaction model with history
└── Main.java             # CLI interface
```

## How to Run
```bash
javac *.java
java Main
```

## Sample Output
```
=============================
   Welcome to JavaBank!
=============================

--- MAIN MENU ---
1. Create Account
2. Deposit
3. Withdraw
4. Transfer
5. View Transaction History
6. View All Accounts
7. Exit
```
