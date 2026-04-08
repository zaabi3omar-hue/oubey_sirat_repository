package com.desktop_app;

import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sqliteconnection {

    private static final String DB_PATH = Paths.get(
        System.getProperty("user.home"), "siratsqlitedatabase.sqlite"
    ).toString();

    public static Connection Connector() {
        try {
            return DriverManager.getConnection("jdbc:sqlite:" + DB_PATH);
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }

    public static String getDbPath() {
        return DB_PATH;
    }
}
