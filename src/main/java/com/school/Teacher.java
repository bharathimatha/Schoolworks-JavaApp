package com.school;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public final class Teacher {
    private Teacher() {}
    public record TeacherRecord(int id, String name, String subject, String email, String phone) {}

    public static List<TeacherRecord> all() throws SQLException {
        List<TeacherRecord> rows = new ArrayList<>();
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("SELECT id,name,subject,email,phone FROM teachers ORDER BY id DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) rows.add(new TeacherRecord(rs.getInt("id"), rs.getString("name"),
                rs.getString("subject"), rs.getString("email"), rs.getString("phone")));
        }
        return rows;
    }

    public static void add(String name, String subject, String email, String phone) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO teachers(name,subject,email,phone) VALUES(?,?,?,?)")) {
            ps.setString(1, name); ps.setString(2, subject);
            ps.setString(3, email); ps.setString(4, phone); ps.executeUpdate();
        }
    }

    public static boolean delete(int id) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("DELETE FROM teachers WHERE id=?")) {
            ps.setInt(1, id); return ps.executeUpdate() == 1;
        }
    }
}
