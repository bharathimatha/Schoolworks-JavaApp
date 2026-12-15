package com.school;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.Statement;

@WebListener
public class DatabaseInitializer implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
        // MySQL healthcheck in Compose controls startup order. Retry briefly as an extra safeguard.
        Exception last = null;
        for (int attempt = 1; attempt <= 30; attempt++) {
            try (Connection connection = Database.connect();
                 Statement statement = connection.createStatement()) {
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS users (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      username VARCHAR(50) NOT NULL UNIQUE,
                      password_hash VARCHAR(100) NOT NULL,
                      role VARCHAR(20) NOT NULL
                    )
                    """);
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS students (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      age INT,
                      class_name VARCHAR(50),
                      email VARCHAR(100),
                      phone VARCHAR(20)
                    )
                    """);
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS teachers (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      subject VARCHAR(50),
                      email VARCHAR(100),
                      phone VARCHAR(20)
                    )
                    """);
                event.getServletContext().log("School database tables are ready.");
                return;
            } catch (Exception exception) {
                last = exception;
                try { Thread.sleep(2000); }
                catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Interrupted while waiting for MySQL", interrupted);
                }
            }
        }
        throw new RuntimeException("Could not initialize database after retries", last);
    }
}
