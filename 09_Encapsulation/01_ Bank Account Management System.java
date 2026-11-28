import java.util.Scanner;

class BankAccount {
    // Private attributes - Encapsulation
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    // Parameterized constructor
    public BankAccount(String accountNumber, String accountHolderName,
                       double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("Account Details:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: $" + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the account number:");
        String accountNumber = sc.nextLine();

        System.out.println("Enter the account holder's name:");
        String accountHolderName = sc.nextLine();

        System.out.println("Enter the initial balance:");
        double initialBalance = sc.nextDouble();

        sc.nextLine();

        System.out.println("Enter the account type:");
        String accountType = sc.nextLine();

        // Create BankAccount object
        BankAccount account = new BankAccount(
            accountNumber,
            accountHolderName,
            initialBalance,
            accountType
        );

        // Display initial details
        account.displayAccountDetails();

        // Deposit
        System.out.println("Enter deposit amount:");
        double depositAmount = sc.nextDouble();

        if (account.deposit(depositAmount)) {
            System.out.println("Deposit Successful. Updated Balance: $" 
                               + account.getBalance());
        } else {
            System.out.println("Invalid Transaction");
        }

        // Withdraw
        System.out.println("Enter withdrawal amount:");
        double withdrawalAmount = sc.nextDouble();

        if (account.withdraw(withdrawalAmount)) {
            System.out.println("Withdrawal Successful. Updated Balance: $" 
                               + account.getBalance());
        } else {
            System.out.println("Invalid Transaction");
        }

        // Display final details
        account.displayAccountDetails();

        sc.close();
    }
}
