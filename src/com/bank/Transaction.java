package com.bank;

import java.time.LocalDateTime;

public class Transaction {
    private long transactionId;
    private long accountId;
    private String type; // Deposit, Withdraw, Transfer-In, Transfer-Out
    private double amount;
    private LocalDateTime timestamp;

    public Transaction() { }

    public Transaction(long accountId, String type, double amount) {
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public long getTransactionId() { return transactionId; }
    public void setTransactionId(long transactionId) { this.transactionId = transactionId; }

    public long getAccountId() { return accountId; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + type + " : " + amount;
    }
}
