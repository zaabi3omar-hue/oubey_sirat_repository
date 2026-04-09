package com.desktop_app;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;

public class Sqliteconnection {
    private static final String PRIMARY_DB_FILE = "siratsqlitedatabase.db";
    private static final String LEGACY_DB_FILE = "siratsqlitedatabase.sqlite";

    public static Connection Connector()
    {
        try {
            Class.forName("org.sqlite.JDBC");
            String databaseUrl = "jdbc:sqlite:" + resolveDatabasePath().toString().replace('\\', '/');
            return DriverManager.getConnection(databaseUrl);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Path getDatabasePath() {
        return resolveDatabasePath();
    }

    private static Path resolveDatabasePath() {
        Path workingDirectory = Paths.get(System.getProperty("user.dir")).toAbsolutePath().normalize();
        Path primaryPath = workingDirectory.resolve(PRIMARY_DB_FILE);

        if (Files.exists(primaryPath)) {
            return primaryPath;
        }

        Path legacyPath = workingDirectory.resolve(LEGACY_DB_FILE);
        if (Files.exists(legacyPath)) {
            return legacyPath;
        }

        return primaryPath;
    }
}
