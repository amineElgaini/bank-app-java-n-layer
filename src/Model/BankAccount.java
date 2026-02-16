package model;

import java.util.ArrayList;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private String password;
    private ArrayList<String> transactions;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance, String password) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.password = password;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance $" + initialBalance);
    }

    // Business logic helpers
    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited $" + amount);
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew $" + amount);
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    public void displayBalance() {
        System.out.println(accountHolder + " (" + accountNumber + ") Balance: $" + balance);
    }

    public void showTransactions() {
        System.out.println("=== Transactions for " + accountHolder + " ===");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
    public ArrayList<String> getTransactions() { return transactions; }
}