package com.bank;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // ✅ Add a transaction record
    public static void addTransaction(Transaction t) throws SQLException {
        String sql = "INSERT INTO transactions (accountId, type, amount, timestamp) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, t.getAccountId());
            ps.setString(2, t.getType());
            ps.setDouble(3, t.getAmount());
            ps.setObject(4, t.getTimestamp());
            ps.executeUpdate();
        }
    }

    // ✅ Fetch all transactions for a given account
    public static List<Transaction> getTransactionsByAccountId(long accountId) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE accountId = ? ORDER BY timestamp DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaction t = new Transaction(
                        rs.getLong("accountId"),
                        rs.getString("type"),
                        rs.getDouble("amount")
                );
                t.setTransactionId(rs.getLong("transactionId"));
                transactions.add(t);
            }
        }
        return transactions;
    }
}
