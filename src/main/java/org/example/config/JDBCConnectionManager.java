package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnectionManager {
    private static Connection connection;
    private final static String DB_URL = "jdbc:postgresql://localhost:5432/db_test";
    private final static String DB_USERNAME = "miusuario";
    private final static String DB_PASSWORD = "mipassword";

    public JDBCConnectionManager() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Conexión JDBC cerrada.");
                connection = null;
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
