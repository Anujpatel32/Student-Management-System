package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:db/students.db";
    private static Connection connection = null;

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(URL);
                initializeDatabase(connection);
            } catch (ClassNotFoundException e) {
                System.err.println("SQLite JDBC Driver not found in classpath!");
                e.printStackTrace();
            }
        }
        return connection;
    }

    private static void initializeDatabase(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "email TEXT UNIQUE NOT NULL," +
                    "age INTEGER NOT NULL," +
                    "course TEXT NOT NULL," +
                    "gpa REAL NOT NULL" +
                    ");");
        } catch (SQLException e) {
            System.err.println("Error initializing schema: " + e.getMessage());
        }
    }
}
