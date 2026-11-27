package com.shopsphere.tests.database;

import com.shopsphere.utils.DatabaseUtil;
import org.testng.SkipException;
import org.testng.annotations.Test;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import static org.testng.Assert.assertTrue;

public class DatabaseConnectionTest {
    @Test(description = "Optional JDBC connection smoke test; configure SHOPSPHERE_DB_* first")
    public void databaseConnectionIsAvailable() throws Exception {
        if (System.getenv("SHOPSPHERE_DB_URL") == null || System.getenv("SHOPSPHERE_DB_URL").isBlank())
            throw new SkipException("Database test skipped: SHOPSPHERE_DB_URL is not configured");
        try (Connection connection = DatabaseUtil.getConnection(); Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT 1")) {
            assertTrue(result.next());
            assertTrue(result.getInt(1) == 1);
        }
    }
}
