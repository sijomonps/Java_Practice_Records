// Date: 26-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question17_EncapsulationGettersSetters {

    // BankAccount class
    static class BankAccount {
        // Private data members
        private String accountNumber;
        private String accountHolderName;
        private double balance;

        // Getters and setters
        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public String getAccountHolderName() {
            return accountHolderName;
        }

        public void setAccountHolderName(String accountHolderName) {
            this.accountHolderName = accountHolderName;
        }

        public double getBalance() {
            return balance;
        }

        // Setter with validation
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

        // Read input
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        account.setAccountNumber(accNo);

        System.out.print("Enter Account Holder Name: ");
        String holderName = scanner.nextLine();
        account.setAccountHolderName(holderName);

        System.out.print("Enter Initial Balance: Rs. ");
        double bal = scanner.nextDouble();
        account.setBalance(bal);

        // Display details using getters
        System.out.println("\n--- Account Details (Accessed via Getters) ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Holder Name    : " + account.getAccountHolderName());
        System.out.println("Account Balance: Rs. " + account.getBalance());

        scanner.close();
    }
}
