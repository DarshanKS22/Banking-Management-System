package service;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankingService {

    // 1. Add Customer
    public void addCustomer(int id, String name, String phone) {
        String sql = "INSERT INTO customers VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, phone);
            ps.executeUpdate();

            System.out.println("Customer added successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. Create Account
    public void createAccount(int accId, int custId,
                              String type, double balance) {
        String sql =
                "INSERT INTO accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accId);
            ps.setInt(2, custId);
            ps.setString(3, type);
            ps.setDouble(4, balance);
            ps.executeUpdate();

            System.out.println("Account created successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Deposit
public void deposit(int accId, double amount) {

    String updateSQL =
        "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

    String insertTxnSQL =
        "INSERT INTO transactions (account_id, amount, txn_type) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false); // TRANSACTION START

        // Update balance
        PreparedStatement updateStmt = con.prepareStatement(updateSQL);
        updateStmt.setDouble(1, amount);
        updateStmt.setInt(2, accId);
        int rows = updateStmt.executeUpdate();

        if (rows == 0) {
            throw new Exception("Account does not exist");
        }

        // Insert transaction record
        PreparedStatement txnStmt = con.prepareStatement(insertTxnSQL);
        txnStmt.setInt(1, accId);
        txnStmt.setDouble(2, amount);
        txnStmt.setString(3, "DEPOSIT");
        txnStmt.executeUpdate();

        con.commit();
        System.out.println("Deposit successful");

    } catch (Exception e) {
        System.out.println("Deposit failed: " + e.getMessage());
    }
}


    // 4. Withdraw (trigger will validate)
public void withdraw(int accId, double amount) {

    String lockSQL =
        "SELECT balance FROM accounts WHERE account_id = ? FOR UPDATE";

    String updateSQL =
        "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

    String insertTxnSQL =
        "INSERT INTO transactions (account_id, amount, txn_type) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        // Lock account
        PreparedStatement lockStmt = con.prepareStatement(lockSQL);
        lockStmt.setInt(1, accId);
        ResultSet rs = lockStmt.executeQuery();

        if (!rs.next()) {
            throw new Exception("Account does not exist");
        }

        // Update balance (trigger checks negative)
        PreparedStatement updateStmt = con.prepareStatement(updateSQL);
        updateStmt.setDouble(1, amount);
        updateStmt.setInt(2, accId);
        updateStmt.executeUpdate();

        // Insert transaction
        PreparedStatement txnStmt = con.prepareStatement(insertTxnSQL);
        txnStmt.setInt(1, accId);
        txnStmt.setDouble(2, amount);
        txnStmt.setString(3, "WITHDRAW");
        txnStmt.executeUpdate();

        con.commit();
        System.out.println("Withdrawal successful");

    } catch (Exception e) {
        System.out.println("Withdrawal failed: " + e.getMessage());
    }
}



    // 5. Transfer (ACID)
public void transfer(int fromAcc, int toAcc, double amount) {

    String lockSQL =
        "SELECT balance FROM accounts WHERE account_id = ? FOR UPDATE";

    String debitSQL =
        "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

    String creditSQL =
        "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

    String insertTxnSQL =
        "INSERT INTO transactions (account_id, amount, txn_type) VALUES (?, ?, ?)";

    String insertTransferSQL =
        "INSERT INTO transfers (from_account, to_account, amount) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        // Lock FROM account
        PreparedStatement lockFrom = con.prepareStatement(lockSQL);
        lockFrom.setInt(1, fromAcc);
        ResultSet rsFrom = lockFrom.executeQuery();
        if (!rsFrom.next()) {
            throw new Exception("From account does not exist");
        }

        // Lock TO account
        PreparedStatement lockTo = con.prepareStatement(lockSQL);
        lockTo.setInt(1, toAcc);
        ResultSet rsTo = lockTo.executeQuery();
        if (!rsTo.next()) {
            throw new Exception("To account does not exist");
        }

        // Debit
        PreparedStatement debitStmt = con.prepareStatement(debitSQL);
        debitStmt.setDouble(1, amount);
        debitStmt.setInt(2, fromAcc);
        debitStmt.executeUpdate();

        // Credit
        PreparedStatement creditStmt = con.prepareStatement(creditSQL);
        creditStmt.setDouble(1, amount);
        creditStmt.setInt(2, toAcc);
        creditStmt.executeUpdate();

        // Insert transactions
        PreparedStatement txnStmt = con.prepareStatement(insertTxnSQL);

        txnStmt.setInt(1, fromAcc);
        txnStmt.setDouble(2, amount);
        txnStmt.setString(3, "TRANSFER_DEBIT");
        txnStmt.executeUpdate();

        txnStmt.setInt(1, toAcc);
        txnStmt.setDouble(2, amount);
        txnStmt.setString(3, "TRANSFER_CREDIT");
        txnStmt.executeUpdate();

        // Insert transfer record
        PreparedStatement transferStmt = con.prepareStatement(insertTransferSQL);
        transferStmt.setInt(1, fromAcc);
        transferStmt.setInt(2, toAcc);
        transferStmt.setDouble(3, amount);
        transferStmt.executeUpdate();

        con.commit();
        System.out.println("Transfer successful");

    } catch (Exception e) {
        System.out.println("Transfer failed: " + e.getMessage());
    }
}


    // 6. View Transactions
    public void viewTransactions(int accId) {
        String sql =
                "SELECT * FROM transactions WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("txn_id") + " | " +
                        rs.getString("txn_type") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getTimestamp("txn_date"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


public void viewTransferHistoryByDate(
        int accountId,
        String startDate,
        String endDate) {

    String sql =
        "SELECT transfer_id, from_account, to_account, amount, transfer_date " +
        "FROM transfers " +
        "WHERE (from_account = ? OR to_account = ?) " +
        "AND transfer_date BETWEEN ? AND ? " +
        "ORDER BY transfer_date";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, accountId);
        ps.setInt(2, accountId);
        ps.setString(3, startDate);
        ps.setString(4, endDate);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- Transfer History ---");
        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println(
                "Transfer ID: " + rs.getInt("transfer_id") +
                " | From: " + rs.getInt("from_account") +
                " | To: " + rs.getInt("to_account") +
                " | Amount: " + rs.getDouble("amount") +
                " | Date: " + rs.getTimestamp("transfer_date")
            );
        }

        if (!found) {
            System.out.println("No transfers found in given date range.");
        }

    } catch (Exception e) {
        System.out.println("Error fetching transfer history: " + e.getMessage());
    }
}   
 public void viewAllCustomers() {

    String sql = "SELECT customer_id, name, phone FROM customers";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("\n--- ALL CUSTOMERS ---");

        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(
                "ID: " + rs.getInt("customer_id") +
                " | Name: " + rs.getString("name") +
                " | Phone: " + rs.getString("phone")
            );
        }

        if (!found) {
            System.out.println("No customers found.");
        }

    } catch (Exception e) {
        System.out.println("Error fetching customers: " + e.getMessage());
    }
}
  public void viewAllAccounts() {

    String sql =
        "SELECT a.account_id, c.name, a.account_type, a.balance " +
        "FROM accounts a " +
        "JOIN customers c ON a.customer_id = c.customer_id";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("\n--- ALL ACCOUNTS ---");

        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(
                "Account ID: " + rs.getInt("account_id") +
                " | Customer: " + rs.getString("name") +
                " | Type: " + rs.getString("account_type") +
                " | Balance: " + rs.getDouble("balance")
            );
        }

        if (!found) {
            System.out.println("No accounts found.");
        }

    } catch (Exception e) {
        System.out.println("Error fetching accounts: " + e.getMessage());
    }
}
  
public void viewAccountsByCustomerId(int customerId) {

    String sql =
        "SELECT a.account_id, a.account_type, a.balance " +
        "FROM accounts a " +
        "WHERE a.customer_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, customerId);
        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- Accounts for Customer ID " + customerId + " ---");

        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(
                "Account ID: " + rs.getInt("account_id") +
                " | Type: " + rs.getString("account_type") +
                " | Balance: " + rs.getDouble("balance")
            );
        }

        if (!found) {
            System.out.println("No accounts found for this customer.");
        }

    } catch (Exception e) {
        System.out.println("Error fetching accounts: " + e.getMessage());
    }
}

}
