// Exercise 33: Transaction Handling in JDBC
// Objective: Use JDBC transactions.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TransactionDemo {
    private static final String URL  = "jdbc:mysql://localhost:3306/bank";
    private static final String USER = "root";
    private static final String PASS = "password";

    public static void setupAccounts(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        stmt.executeUpdate("""
            CREATE TABLE IF NOT EXISTS accounts (
                id INT PRIMARY KEY,
                holder VARCHAR(100),
                balance DECIMAL(10,2)
            )
        """);
        stmt.executeUpdate("DELETE FROM accounts");
        stmt.executeUpdate("INSERT INTO accounts VALUES (1, 'Alice', 1000.00)");
        stmt.executeUpdate("INSERT INTO accounts VALUES (2, 'Bob',    500.00)");
        System.out.println("Accounts set up: Alice=1000, Bob=500");
    }

    public static void transfer(Connection conn, int fromId, int toId, double amount) throws SQLException {
        conn.setAutoCommit(false);
        try {
            PreparedStatement debit = conn.prepareStatement(
                "UPDATE accounts SET balance = balance - ? WHERE id = ?");
            debit.setDouble(1, amount);
            debit.setInt(2, fromId);
            debit.executeUpdate();

            PreparedStatement credit = conn.prepareStatement(
                "UPDATE accounts SET balance = balance + ? WHERE id = ?");
            credit.setDouble(1, amount);
            credit.setInt(2, toId);
            credit.executeUpdate();

            conn.commit();
            System.out.println("Transfer of $" + amount + " successful.");
        } catch (SQLException e) {
            conn.rollback();
            System.out.println("Transfer failed, rolled back: " + e.getMessage());
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public static void printBalances(Connection conn) throws SQLException {
        ResultSet rs = conn.createStatement().executeQuery("SELECT holder, balance FROM accounts");
        System.out.println("Current balances:");
        while (rs.next()) {
            System.out.printf("  %-10s $%.2f%n", rs.getString("holder"), rs.getDouble("balance"));
        }
    }

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            setupAccounts(conn);
            printBalances(conn);
            transfer(conn, 1, 2, 200.00);
            printBalances(conn);
        } catch (SQLException e) {
            System.out.println("DB error: " + e.getMessage());
        }
    }
}
