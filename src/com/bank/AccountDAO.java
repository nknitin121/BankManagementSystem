package com.bank;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {
    public static long createAccount(Account acc) throws SQLException {
        String sql = "INSERT INTO accounts (name, balance) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, acc.getOwnerName());
            ps.setDouble(2, acc.getBalance());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getLong(1);
            }
        }
        return -1;
    }


    public static Account getAccount(long accountId) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE accountId=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Account(
                        rs.getLong("accountId"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                );
            }
        }
        return null;
    }

    public static void updateBalance(long accountId, double newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance=? WHERE accountId=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setLong(2, accountId);
            ps.executeUpdate();
        }
    }

    public static void deleteAccount(long accountId) throws SQLException {
        String sql1 = "DELETE FROM transactions WHERE accountId=?";
        String sql2 = "DELETE FROM accounts WHERE accountId=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps1 = con.prepareStatement(sql1);
             PreparedStatement ps2 = con.prepareStatement(sql2)) {
            con.setAutoCommit(false);
            ps1.setLong(1, accountId);
            ps1.executeUpdate();

            ps2.setLong(1, accountId);
            ps2.executeUpdate();
            con.commit();
        } catch (SQLException e) {
            throw e;
        }
    }

    public static List<Account> getAllAccounts() throws SQLException {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Account(
                        rs.getLong("accountId"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                ));
            }
        }
        return list;
    }

    public static synchronized void deposit(long accountId, double amount) throws SQLException {
        Account acc = getAccount(accountId);
        if (acc == null) throw new IllegalArgumentException("Account not found");
        double newBalance = acc.getBalance() + amount;
        updateBalance(accountId, newBalance);
        TransactionDAO.addTransaction(new Transaction(accountId, "Deposit", amount));
    }

    public static synchronized void withdraw(long accountId, double amount) throws SQLException {
        Account acc = getAccount(accountId);
        if (acc == null) throw new IllegalArgumentException("Account not found");
        if (acc.getBalance() < amount) throw new IllegalArgumentException("Insufficient balance");
        double newBalance = acc.getBalance() - amount;
        updateBalance(accountId, newBalance);
        TransactionDAO.addTransaction(new Transaction(accountId, "Withdraw", amount));
    }

    public static void transfer(long fromAcc, long toAcc, double amount) throws SQLException {
        String getSql = "SELECT balance FROM accounts WHERE accountId=?";
        String updateSql = "UPDATE accounts SET balance=? WHERE accountId=?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            double fromBalance, toBalance;

            try (PreparedStatement ps = con.prepareStatement(getSql)) {
                ps.setLong(1, fromAcc);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) throw new IllegalArgumentException("From account not found");
                fromBalance = rs.getDouble(1);
            }

            if (fromBalance < amount)
                throw new IllegalArgumentException("Insufficient balance");

            try (PreparedStatement ps = con.prepareStatement(getSql)) {
                ps.setLong(1, toAcc);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) throw new IllegalArgumentException("To account not found");
                toBalance = rs.getDouble(1);
            }

            try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                ps.setDouble(1, fromBalance - amount);
                ps.setLong(2, fromAcc);
                ps.executeUpdate();

                ps.setDouble(1, toBalance + amount);
                ps.setLong(2, toAcc);
                ps.executeUpdate();
            }

            TransactionDAO.addTransaction(new Transaction(fromAcc, "Transfer-Out", amount));
            TransactionDAO.addTransaction(new Transaction(toAcc, "Transfer-In", amount));

            con.commit();
        }
    }

}

