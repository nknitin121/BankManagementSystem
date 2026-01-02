package com.bank;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class BankApp {

    private static final Scanner sc = new Scanner(System.in);
    private static User currentUser = null;

    public static void main(String[] args) {
        System.out.println("=== Welcome to Bank Management System ===");

        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("\n1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1" -> loggedIn = loginUser();
                    case "2" -> registerUser();
                    case "0" -> System.exit(0);
                    default -> System.out.println("Invalid option, try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n✅ Login successful! Welcome "
                + currentUser.getUsername() + " (" + currentUser.getRole() + ")");

        mainMenu();
        sc.close();
        System.out.println("Logging out... Goodbye!");
    }

    // 🔐 Login
    private static boolean loginUser() throws SQLException {
        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        System.out.print("Enter password: ");
        String password = sc.nextLine().trim();

        User user = UserDAO.login(username, password);
        if (user != null) {
            currentUser = user;
            return true;
        }
        System.out.println("❌ Invalid credentials.");
        return false;
    }

    // 📝 Register
    private static void registerUser() throws SQLException {
        System.out.print("Choose username: ");
        String username = sc.nextLine().trim();

        System.out.print("Choose password: ");
        String password = sc.nextLine().trim();

        System.out.print("Enter role (ADMIN/CUSTOMER): ");
        String role = sc.nextLine().trim().toUpperCase();

        if (UserDAO.registerUser(username, password, role)) {
            System.out.println("✅ Registration successful! You can now login.");
        }
    }

    // 🏦 Main Menu
    private static void mainMenu() {

        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {

                    case "1" -> {
                        System.out.print("Enter name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Initial deposit: ");
                        double init = Double.parseDouble(sc.nextLine().trim());

                        Account acc = new Account(0, name, init);
                        long id = AccountDAO.createAccount(acc);

                        System.out.println("✅ Account created successfully.");
                        System.out.println("🆔 Account Number: " + id);
                    }

                    case "2" -> {
                        System.out.print("Enter account number: ");
                        long accNo = Long.parseLong(sc.nextLine().trim());

                        Account acc = AccountDAO.getAccount(accNo);
                        System.out.println(acc == null ? "Account not found." : acc);
                    }

                    case "3" -> {
                        System.out.print("Account number: ");
                        long accNo = Long.parseLong(sc.nextLine().trim());

                        System.out.print("Amount to deposit: ");
                        double amt = Double.parseDouble(sc.nextLine().trim());

                        AccountDAO.deposit(accNo, amt);
                        System.out.println("✅ Deposit successful.");
                    }

                    case "4" -> {
                        System.out.print("Account number: ");
                        long accNo = Long.parseLong(sc.nextLine().trim());

                        System.out.print("Amount to withdraw: ");
                        double amt = Double.parseDouble(sc.nextLine().trim());

                        AccountDAO.withdraw(accNo, amt);
                        System.out.println("✅ Withdrawal successful.");
                    }

                    case "5" -> {
                        System.out.print("From account number: ");
                        long from = Long.parseLong(sc.nextLine().trim());

                        System.out.print("To account number: ");
                        long to = Long.parseLong(sc.nextLine().trim());

                        System.out.print("Amount to transfer: ");
                        double amt = Double.parseDouble(sc.nextLine().trim());

                        AccountDAO.transfer(from, to, amt);
                        System.out.println("✅ Transfer successful.");
                    }

                    case "6" -> {
                        List<Account> accounts = AccountDAO.getAllAccounts();
                        accounts.forEach(System.out::println);
                    }

                    case "7" -> {
                        if (!"ADMIN".equals(currentUser.getRole())) {
                            System.out.println("❌ Only ADMIN can delete accounts.");
                            break;
                        }
                        System.out.print("Enter account number to delete: ");
                        long accNo = Long.parseLong(sc.nextLine().trim());
                        AccountDAO.deleteAccount(accNo);
                        System.out.println("✅ Account deleted (if existed).");
                    }

                    case "8" -> {
                        System.out.print("Enter account number: ");
                        long accNo = Long.parseLong(sc.nextLine().trim());

                        List<Transaction> history =
                                TransactionDAO.getTransactionsByAccountId(accNo);

                        if (history.isEmpty()) {
                            System.out.println("No transactions found.");
                        } else {
                            history.forEach(System.out::println);
                        }
                    }

                    case "9" -> {
                        System.out.println("Simulating concurrent transactions...");

                        Thread t1 = new TransactionThread("deposit", 1001, 0, 5000);
                        Thread t2 = new TransactionThread("withdraw", 1001, 0, 2000);
                        Thread t3 = new TransactionThread("transfer", 1001, 1002, 1500);

                        t1.start();
                        t2.start();
                        t3.start();

                        t1.join();
                        t2.join();
                        t3.join();

                        System.out.println("✅ All concurrent transactions completed!");
                    }

                    case "0" -> running = false;

                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Banking Menu ---");
        System.out.println("1. Create Account");
        System.out.println("2. View Account");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. List All Accounts");
        System.out.println("7. Delete Account (Admin Only)");
        System.out.println("8. View Transaction History");
        System.out.println("9. Simulate Multi-Threaded Transactions");
        System.out.println("0. Logout");
        System.out.print("Enter choice: ");
    }
}
