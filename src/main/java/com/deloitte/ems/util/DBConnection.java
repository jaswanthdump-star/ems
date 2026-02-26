package com.deloitte.ems.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Singleton utility class that provides a single shared JDBC Connection.
 * Connection parameters are read from db.properties on the classpath.
 */
public class DBConnection {

    private static DBConnection instance;
    private Connection connection;

    // -------------------------------------------------------
    // Private constructor – load driver and open connection
    // -------------------------------------------------------
    private DBConnection() {
        try {
            Properties props = loadProperties();
            String driver   = props.getProperty("db.driver");
            String url      = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            Class.forName(driver);
            this.connection = DriverManager.getConnection(url, username, password);

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("JDBC driver not found: " + e.getMessage(), e);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to open database connection: " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------
    // Singleton accessor
    // -------------------------------------------------------

    /**
     * Returns the single DBConnection instance.
     * Creates a new instance (and connection) if the current one is closed or absent.
     */
    public static synchronized DBConnection getInstance() {
        try {
            if (instance == null || instance.connection == null || instance.connection.isClosed()) {
                instance = new DBConnection();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error checking connection state: " + e.getMessage(), e);
        }
        return instance;
    }

    // -------------------------------------------------------
    // Public API
    // -------------------------------------------------------

    /** Returns the underlying JDBC Connection. */
    public Connection getConnection() {
        return connection;
    }

    // -------------------------------------------------------
    // Helpers
    // -------------------------------------------------------

    private Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = getClass().getClassLoader()
                                        .getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new RuntimeException("db.properties not found on classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load db.properties: " + e.getMessage(), e);
        }
        return props;
    }
}
