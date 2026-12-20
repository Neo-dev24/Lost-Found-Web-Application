/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.dao;
import com.lostfound.model.User;
import com.lostfound.util.DBConnection;
import com.lostfound.util.PasswordUtil;

import java.sql.*;

/**
 *
 * @author siyan
 */

public class UserDAO {

    private User map(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getInt("UserID"));
        u.setFullName(rs.getString("FullName"));
        u.setEmail(rs.getString("Email"));
        u.setPassword(rs.getString("Password"));
        u.setContactNumber(rs.getString("ContactNumber"));
        return u;
    }

    public boolean emailExists(String email, int excludeUserId) throws SQLException {
        String sql = "SELECT 1 FROM Users WHERE Email = ? AND UserID <> ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, excludeUserId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public boolean register(User u) throws SQLException {
        String sql = "INSERT INTO Users (FullName, Email, Password, ContactNumber) VALUES (?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getFullName());
            ps.setString(2, u.getEmail());
            ps.setString(3, PasswordUtil.hash(u.getPassword()));
            ps.setString(4, u.getContactNumber());
            return ps.executeUpdate() > 0;
        }
    }

    public User login(String email, String plainPassword) throws SQLException {
        String sql = "SELECT * FROM Users WHERE Email = ? AND Password = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, PasswordUtil.hash(plainPassword));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /** newPassword may be null or empty, in which case the password is left unchanged. */
    public boolean update(User u, String newPassword) throws SQLException {
        boolean changePw = newPassword != null && !newPassword.isEmpty();
        String sql = changePw
            ? "UPDATE Users SET FullName=?, Email=?, ContactNumber=?, Password=? WHERE UserID=?"
            : "UPDATE Users SET FullName=?, Email=?, ContactNumber=? WHERE UserID=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getFullName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getContactNumber());
            if (changePw) {
                ps.setString(4, PasswordUtil.hash(newPassword));
                ps.setInt(5, u.getUserId());
            } else {
                ps.setInt(4, u.getUserId());
            }
            return ps.executeUpdate() > 0;
        }
    }
}
