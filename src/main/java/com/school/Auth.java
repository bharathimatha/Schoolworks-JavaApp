package com.school;

import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public final class Auth {
    private Auth() {}

    public static boolean register(String username, String password, String role) throws SQLException {
        String sql = "INSERT INTO users(username, password_hash, role) VALUES (?, ?, ?)";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, BCrypt.hashpw(password, BCrypt.gensalt()));
            statement.setString(3, role);
            return statement.executeUpdate() == 1;
        }
    }

    public static String[] login(String username, String password) throws SQLException {
        String sql = "SELECT username, password_hash, role FROM users WHERE username = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next() && BCrypt.checkpw(password, result.getString("password_hash"))) {
                    return new String[]{result.getString("username"), result.getString("role")};
                }
            }
        }
        return null;
    }
}
