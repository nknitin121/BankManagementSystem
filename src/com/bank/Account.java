package com.bank;

import java.io.Serializable;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private final long accountId;
    private final String ownerName;
    private double balance;

    public Account(long accountId, String ownerName, double initialBalance) {
        this.accountId = accountId;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public long getAccountId() { return accountId; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) { this.balance = balance; }

    // Deposit method to add money
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }

    // Withdraw method to deduct money if balance sufficient
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        this.balance -= amount;
    }

    // Transfer method to transfer money to another account
    public void transferTo(Account other, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient balance for transfer");
        }
        this.balance -= amount;
        other.balance += amount;
    }

    @Override
    public String toString() {
        return "Account[" + accountId + "] Name: " + ownerName + ", Balance: " + String.format("%.2f", balance);
    }
}
