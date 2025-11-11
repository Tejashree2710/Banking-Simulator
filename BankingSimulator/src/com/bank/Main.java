package com.bank;

import java.util.Scanner;
import com.bank.exceptions.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        boolean exit = false;
        System.out.println("===== Welcome to Banking System Simulator =====");
        while (!exit) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show Balance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> transfer();
                    case 5 -> showBalance();
                    case 6 -> { exit = true; System.out.println("Goodbye!"); }
                    default -> System.out.println("Invalid choice! Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
            }
        }
    }

    private static void createAccount() {
        try {
            System.out.print("Enter your full name: ");
            String name = sc.nextLine();
            Account acc = bank.createAccount(name);
            System.out.println("Account created successfully!");
            System.out.println("Your Account Number: " + acc.getAccountNumber());
        } catch (InvalidNameException e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void deposit() {
        try {
            System.out.print("Enter account number: ");
            String accNo = sc.nextLine();
            System.out.print("Enter amount to deposit: ");
            double amt = Double.parseDouble(sc.nextLine());
            bank.deposit(accNo, amt);
            System.out.println("Amount deposited successfully!");
        } catch (AccountNotFoundException | InvalidAmountException e) { System.out.println("Error: " + e.getMessage()); }
          catch (NumberFormatException e) { System.out.println("Invalid amount format!"); }
    }

    private static void withdraw() {
        try {
            System.out.print("Enter account number: ");
            String accNo = sc.nextLine();
            System.out.print("Enter amount to withdraw: ");
            double amt = Double.parseDouble(sc.nextLine());
            bank.withdraw(accNo, amt);
            System.out.println("Amount withdrawn successfully!");
        } catch (AccountNotFoundException | InvalidAmountException | InsufficientBalanceException e) { System.out.println("Error: " + e.getMessage()); }
          catch (NumberFormatException e) { System.out.println("Invalid amount format!"); }
    }

    private static void transfer() {
        try {
            System.out.print("Enter source account number: ");
            String fromAcc = sc.nextLine();
            System.out.print("Enter destination account number: ");
            String toAcc = sc.nextLine();
            System.out.print("Enter amount to transfer: ");
            double amt = Double.parseDouble(sc.nextLine());
            bank.transfer(fromAcc, toAcc, amt);
            System.out.println("Transfer successful!");
        } catch (AccountNotFoundException | InvalidAmountException | InsufficientBalanceException e) { System.out.println("Error: " + e.getMessage()); }
          catch (NumberFormatException e) { System.out.println("Invalid amount format!"); }
    }

    private static void showBalance() {
        try {
            System.out.print("Enter account number: ");
            String accNo = sc.nextLine();
            bank.showBalance(accNo);
        } catch (AccountNotFoundException e) { System.out.println("Error: " + e.getMessage()); }
    }
}
