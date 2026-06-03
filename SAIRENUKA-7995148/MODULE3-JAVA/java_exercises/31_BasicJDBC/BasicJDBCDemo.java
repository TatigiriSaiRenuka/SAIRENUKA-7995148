// Exercise 31: Basic JDBC Connection
// Objective: Connect Java with a relational database.
// Note: Requires a running MySQL/SQLite database and JDBC driver on classpath.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BasicJDBCDemo {
    // Update these for your environment:
    private static final String URL  = "jdbc:mysql://localhost:3306/school";
    private static final String USER = "root";
    private static final String PASS = "password";

    public static void main(String[] args) {
        System.out.println("Connecting to database...");

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            System.out.println("Connected successfully!");

            // Create table if not exists
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS students (
                    id   INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    grade CHAR(1)
                )
            """);

            // Insert sample data
            stmt.executeUpdate("INSERT INTO students (name, grade) VALUES ('Alice', 'A')");
            stmt.executeUpdate("INSERT INTO students (name, grade) VALUES ('Bob',   'B')");
            stmt.executeUpdate("INSERT INTO students (name, grade) VALUES ('Carol', 'A')");

            // Select and display
            ResultSet rs = stmt.executeQuery("SELECT id, name, grade FROM students");
            System.out.println("\nStudents:");
            System.out.printf("%-5s %-20s %s%n", "ID", "Name", "Grade");
            System.out.println("-".repeat(30));
            while (rs.next()) {
                System.out.printf("%-5d %-20s %s%n",
                        rs.getInt("id"), rs.getString("name"), rs.getString("grade"));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            System.out.println("Make sure MySQL is running and credentials are correct.");
        }
    }
}
