package org.hbdev.daos;

import lombok.extern.slf4j.Slf4j;
import org.hbdev.constants.DatabaseProperties;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Slf4j
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private static Connection connection;


    private DatabaseConnection() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");


            connection = DriverManager.getConnection(
                    DatabaseProperties.DATABASE_URL,
                    DatabaseProperties.DATABASE_USER,
                    DatabaseProperties.DATABASE_PASSWORD
            );

            log.info("✅ Connected to MySQL database!");
        } catch (ClassNotFoundException e) {
            log.error("❌ MySQL Driver not found!", e);
            throw new RuntimeException("MySQL Driver not found", e);
        } catch (SQLException e) {
            log.error("❌ Database connection failed!", e);
            throw new RuntimeException("Failed to connect to MySQL", e);
        }
    }


    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        } else {
            log.warn("Already connected to database");
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                log.info("🔒 MySQL connection closed.");
                connection = null;
            } catch (SQLException e) {
                log.error("❌ Error closing connection.", e);
                throw new RuntimeException(e);
            }
        }
    }
}
