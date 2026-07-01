package com.jdbctask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String username = "root";
    private static final String password = "king";
    private static final String jdbcUrl = "jdbc:mysql://localhost:3306/";

    public static Connection getConnectionToServer() throws SQLException {
        return DriverManager.getConnection(jdbcUrl, username, password);
    }

    public static Connection getConnection() throws SQLException {

        String dbname = InputUtil.getDbname();

        if (dbname == null) {
            throw new SQLException("Database name is not selected.");
        }

        return DriverManager.getConnection(jdbcUrl + dbname, username, password);
    }

    public static void close(AutoCloseable resource) {

        if (resource != null) {
            try {
                resource.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}