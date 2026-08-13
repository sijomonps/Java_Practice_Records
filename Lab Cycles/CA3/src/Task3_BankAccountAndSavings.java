// Date: 13-08-2026

class BankAccount {
    private String accountNumber;
    private double balance;

    // Constructor
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    // Constructor
    SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    // Calculate one year's interest using getter
    double calculateInterest() {
        return (getBalance() * interestRate) / 100;
    }

    // Display account details
    void displayAccountDetails() {
        System.out.println("Savings Account Details");
        System.out.println("-----------------------");
        System.out.println("Account Number : " + getAccountNumber());
        System.out.println("Balance        : Rs. " + getBalance());
        System.out.println("Interest Rate  : " + interestRate + "%");
        System.out.println("Annual Interest: Rs. " + calculateInterest());
    }
}

public class Task3_BankAccountAndSavings {
    public static void main(String[] args) {
        // Create savings account object
        SavingsAccount sa = new SavingsAccount("SB101", 25000.0, 5.0);

        // Display details
        sa.displayAccountDetails();
    }
}