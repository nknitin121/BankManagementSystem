package com.bank;

public class TransactionThread extends Thread {
    private long accountIdFrom;
    private long accountIdTo;
    private double amount;
    private String type;

    public TransactionThread(String type, long accountIdFrom, long accountIdTo, double amount) {
        this.type = type;
        this.accountIdFrom = accountIdFrom;
        this.accountIdTo = accountIdTo;
        this.amount = amount;
    }

    @Override
    public void run() {
        try {
            switch (type.toLowerCase()) {
                case "deposit" -> {
                    AccountDAO.deposit(accountIdFrom, amount);
                    System.out.println("[Thread-" + getName() + "] Deposited " + amount + " into account " + accountIdFrom);
                }
                case "withdraw" -> {
                    AccountDAO.withdraw(accountIdFrom, amount);
                    System.out.println("[Thread-" + getName() + "] Withdrawn " + amount + " from account " + accountIdFrom);
                }
                case "transfer" -> {
                    AccountDAO.transfer(accountIdFrom, accountIdTo, amount);
                    System.out.println("[Thread-" + getName() + "] Transferred " + amount + " from " + accountIdFrom + " to " + accountIdTo);
                }
                default -> System.out.println("Invalid transaction type for thread");
            }
        } catch (Exception e) {
            System.out.println("[Thread-" + getName() + "] Error: " + e.getMessage());
        }
    }
}
