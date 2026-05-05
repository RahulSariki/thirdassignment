package com.demo.thirdassignment;
public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    public BankAccount(String accountNumber, String accountHolderName,
                       double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        if (balance < 1000) {
            this.balance = 1000;
        } else {
            this.balance = balance;
        }
    }
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + accountHolderName);
        System.out.println("Initial Balance:" + String.format("%.2f", balance));
        System.out.println("Account Type: " + accountType);
    }
    public void deposit(double amount) {
        System.out.println("\nDepositing:" + amount + "...\n");
        if (amount > 0 && amount <= 50000) {
            balance += amount;
            System.out.println("  Deposit successful! New Balance:" + String.format("%.2f", balance));
        } else {
            System.out.println("Deposit failed! Maximum deposit per transaction is ₹50,000.");
        }
    }
    public void withdraw(double amount) {
        System.out.println("\nWithdrawing" + amount + "...\n");
        if (amount > 0 && balance - amount >= 1000) {
            balance -= amount;
            System.out.println("  Withdrawal successful! New Balance:"
                    + String.format("%.2f", balance));
        } else {
            System.out.println(
                "  Insufficient balance! Minimum ₹1000 must be maintained."
            );
        }
    }
}