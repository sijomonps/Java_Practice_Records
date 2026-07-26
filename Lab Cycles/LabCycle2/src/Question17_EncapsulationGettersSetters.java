package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 17:
 * Write a Java program to demonstrate encapsulation by creating a class
 * with private data members and public getter and setter methods with validation.
 *
 * Concepts Demonstrated:
 * - Data Hiding (private access modifier)
 * - Encapsulation
 * - Public Getters (accessors) and Setters (mutators)
 * - Basic Input Validation inside setter
 */
public class Question17_EncapsulationGettersSetters {

    // BankAccount class demonstrating strict encapsulation
    static class BankAccount {
        // Private fields - cannot be directly accessed or altered from outside the class
        private String accountNumber;
        private String accountHolderName;
        private double balance;

        // Getter for accountNumber
        public String getAccountNumber() {
            return accountNumber;
        }

        // Setter for accountNumber
        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        // Getter for accountHolderName
        public String getAccountHolderName() {
            return accountHolderName;
        }

        // Setter for accountHolderName
        public void setAccountHolderName(String accountHolderName) {
            this.accountHolderName = accountHolderName;
        }

        // Getter for balance
        public double getBalance() {
            return balance;
        }

        // Setter for balance with data validation rule
        public void setBalance(double balance) {
            if (balance >= 0) {
                this.balance = balance;
            } else {
                System.out.println("Validation Error: Balance cannot be negative. Value not updated.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount();

        System.out.println("=== Question 17: Encapsulation with Getters & Setters ===\n");

        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        account.setAccountNumber(accNo); // Using setter

        System.out.print("Enter Account Holder Name: ");
        String holderName = scanner.nextLine();
        account.setAccountHolderName(holderName); // Using setter

        System.out.print("Enter Initial Balance: Rs. ");
        double bal = scanner.nextDouble();
        account.setBalance(bal); // Using setter

        System.out.println("\n--- Account Details (Accessed via Getters) ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Holder Name    : " + account.getAccountHolderName());
        System.out.println("Account Balance: Rs. " + account.getBalance());

        scanner.close();
    }
}
