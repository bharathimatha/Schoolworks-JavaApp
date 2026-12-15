package com.school;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public final class Student {
    private Student() {}
    public record StudentRecord(int id, String name, Integer age, String className, String email, String phone) {}

    public static List<StudentRecord> all() throws SQLException {
        List<StudentRecord> rows = new ArrayList<>();
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("SELECT id,name,age,class_name,email,phone FROM students ORDER BY id DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int age = rs.getInt("age");
                rows.add(new StudentRecord(rs.getInt("id"), rs.getString("name"),
                    rs.wasNull() ? null : age, rs.getString("class_name"),
                    rs.getString("email"), rs.getString("phone")));
            }
        }
        return rows;
    }

    public static void add(String name, int age, String className, String email, String phone) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO students(name,age,class_name,email,phone) VALUES(?,?,?,?,?)")) {
            ps.setString(1, name); ps.setInt(2, age); ps.setString(3, className);
            ps.setString(4, email); ps.setString(5, phone); ps.executeUpdate();
        }
    }

    public static boolean delete(int id) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement("DELETE FROM students WHERE id=?")) {
            ps.setInt(1, id); return ps.executeUpdate() == 1;
        }
    }
}
