package com.demo.thirdassignment;
import java.util.Scanner;
public class BankMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Account Type: ");
        String type = sc.nextLine();
        BankAccount acc = new BankAccount(accNo, name, balance, type);
        acc.displayAccountInfo();
        System.out.print("\nEnter amount to deposit: ");
        double dep1 = sc.nextDouble();
        acc.deposit(dep1);
        System.out.print("\nEnter amount to withdraw: ");
        double wit1 = sc.nextDouble();
        acc.withdraw(wit1);
        System.out.print("\nEnter amount to withdraw: ");
        double wit2 = sc.nextDouble();
        acc.withdraw(wit2);
        System.out.print("\nEnter amount to deposit: ");
        double dep2 = sc.nextDouble();
        acc.deposit(dep2);
        sc.close();
    }
}
