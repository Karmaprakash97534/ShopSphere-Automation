package com.shopsphere.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseUtil {
    private DatabaseUtil() { }

    public static Connection getConnection() throws SQLException {
        String url = requiredEnv("SHOPSPHERE_DB_URL");
        String user = requiredEnv("SHOPSPHERE_DB_USER");
        String password = requiredEnv("SHOPSPHERE_DB_PASSWORD");
        return DriverManager.getConnection(url, user, password);
    }

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required environment variable is not set: " + name);
        }
        return value;
    }
}
