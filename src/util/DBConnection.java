package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBConnection {

    // ── Read from environment variables; fall back to local dev defaults ──────
    private static final String DB_URL  = System.getenv("DB_URL")  != null
            ? System.getenv("DB_URL")
            : "jdbc:mysql://localhost:3306/bankdb";

    private static final String DB_USER = System.getenv("DB_USER") != null
            ? System.getenv("DB_USER")
            : "root";

    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD") != null
            ? System.getenv("DB_PASSWORD")
            : "Bindu1936";

    // ── Derive a no-database URL for CREATE DATABASE step ───────────────────
    // e.g. "jdbc:mysql://host:3306/bankdb" → "jdbc:mysql://host:3306/"
    private static final String DB_SERVER_URL = DB_URL.replaceAll("/[^/]*$", "/");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found in classpath!");
        }
        System.out.println("[DB] Using URL : " + DB_URL);
        System.out.println("[DB] Using User: " + DB_USER);
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (Exception e) {
            throw new RuntimeException("[DB] Failed to connect: " + e.getMessage(), e);
        }
    }

    public static void initializeDatabase() {
        System.out.println("[DB] Initializing database self-healing setup...");

        // Step 1: Connect to server root to create the database if it doesn't exist
        try (Connection conn = DriverManager.getConnection(DB_SERVER_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS bankdb");
            System.out.println("[DB] Database 'bankdb' verified/created.");
        } catch (Exception e) {
            System.err.println("[DB] Error creating database: " + e.getMessage());
        }

        // Step 2: Connect to bankdb to create/modify tables
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Check if users table exists and has 'type' column
            boolean hasTypeColumn = false;
            try {
                ResultSet rs = conn.getMetaData().getColumns("bankdb", null, "users", "type");
                if (rs.next()) {
                    hasTypeColumn = true;
                }
            } catch (Exception e) {
                // Ignore metadata lookup errors
            }

            if (!hasTypeColumn) {
                // Try altering table to add column first, in case table exists
                try {
                    stmt.executeUpdate("ALTER TABLE users ADD COLUMN type VARCHAR(50) NOT NULL DEFAULT 'SAVINGS'");
                    System.out.println("[DB] Added 'type' column to existing 'users' table.");
                } catch (Exception e) {
                    // If alter fails because table doesn't exist, create it
                    stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "name VARCHAR(100) NOT NULL, " +
                            "balance DOUBLE NOT NULL, " +
                            "type VARCHAR(50) NOT NULL" +
                            ")");
                    System.out.println("[DB] Created 'users' table.");
                }
            } else {
                System.out.println("[DB] Table 'users' verified with 'type' column.");
            }

            // Check if transactions table is outdated (missing 'from_acc')
            boolean hasFromAcc = false;
            try {
                ResultSet rs = conn.getMetaData().getColumns("bankdb", null, "transactions", "from_acc");
                if (rs.next()) {
                    hasFromAcc = true;
                }
            } catch (Exception e) {
                // Ignore metadata lookup errors
            }

            if (!hasFromAcc) {
                try {
                    stmt.executeUpdate("DROP TABLE IF EXISTS transactions");
                    System.out.println("[DB] Dropped outdated 'transactions' table.");
                } catch (Exception e) {
                    System.err.println("[DB] Error dropping transactions table: " + e.getMessage());
                }
            }

            // Create transactions table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS transactions (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "from_acc INT NOT NULL, " +
                    "to_acc INT NOT NULL, " +
                    "type VARCHAR(50) NOT NULL, " +
                    "amount DOUBLE NOT NULL, " +
                    "time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP" +
                    ")");
            System.out.println("[DB] Table 'transactions' verified/created.");

        } catch (Exception e) {
            System.err.println("[DB] Error initializing database tables: " + e.getMessage());
            e.printStackTrace();
        }
    }
}