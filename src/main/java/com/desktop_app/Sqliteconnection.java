package com.desktop_app;
import java.sql.Connection;
import java.sql.DriverManager;

public class Sqliteconnection {
    public static Connection Connector()
    {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn =DriverManager.getConnection("jdbc:sqlite:C:/Users/zaabi/Desktop/first project 1/siratsqlitedatabase.sqlite");
            return conn;
        } catch (Exception e) {
            return null;
        }
    }
}
