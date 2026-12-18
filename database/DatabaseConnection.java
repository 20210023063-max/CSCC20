package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages JDBC connections to the local SQLite HRIS database
 * ({@code database/hris.db}).
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:database/hris.db";

    /** Private constructor preventing instantiation of this utility class. */
    private DatabaseConnection() {
    }

    /**
     * Opens and returns a JDBC connection to the SQLite HRIS database.
     *
     * @return an active {@link Connection} to {@code database/hris.db}
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL);
    }
}