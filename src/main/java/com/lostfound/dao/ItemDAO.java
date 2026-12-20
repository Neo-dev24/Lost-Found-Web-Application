/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.dao;
import com.lostfound.model.Item;
import com.lostfound.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author siyan
 */

public class ItemDAO {

    private Item map(ResultSet rs) throws SQLException {
        Item i = new Item();
        i.setItemId(rs.getInt("ItemID"));
        i.setUserId(rs.getInt("UserID"));
        i.setItemName(rs.getString("ItemName"));
        i.setItemType(rs.getString("ItemType"));
        i.setDescription(rs.getString("Description"));
        i.setLocation(rs.getString("Location"));
        i.setDateReported(rs.getDate("DateReported").toString());
        i.setReportType(rs.getString("ReportType"));
        i.setStatus(rs.getString("Status"));
        return i;
    }

    private List<Item> query(String sql, Object... params) throws SQLException {
        List<Item> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int k = 0; k < params.length; k++) ps.setObject(k + 1, params[k]);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public boolean add(Item i) throws SQLException {
        String sql = "INSERT INTO LostFoundItems (UserID, ItemName, ItemType, Description, Location, "
                   + "DateReported, ReportType, Status) VALUES (?,?,?,?,?,?,?,'Unclaimed')";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, i.getUserId());
            ps.setString(2, i.getItemName());
            ps.setString(3, i.getItemType());
            ps.setString(4, i.getDescription());
            ps.setString(5, i.getLocation());
            ps.setDate(6, Date.valueOf(i.getDateReported()));
            ps.setString(7, i.getReportType());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Item> getAll() throws SQLException {
        return query("SELECT * FROM LostFoundItems ORDER BY ItemID DESC");
    }

    public List<Item> getUnclaimed() throws SQLException {
        return query("SELECT * FROM LostFoundItems WHERE Status = 'Unclaimed' ORDER BY ItemID DESC");
    }

    public List<Item> search(String name, String location) throws SQLException {
        return query("SELECT * FROM LostFoundItems WHERE ItemName LIKE ? AND Location LIKE ? ORDER BY ItemID DESC",
                     "%" + name + "%", "%" + location + "%");
    }

    public Item getById(int id) throws SQLException {
        List<Item> list = query("SELECT * FROM LostFoundItems WHERE ItemID = ?", id);
        return list.isEmpty() ? null : list.get(0);
    }

    public boolean update(Item i) throws SQLException {
        String sql = "UPDATE LostFoundItems SET ItemName=?, ItemType=?, Description=?, Location=?, "
                   + "DateReported=?, ReportType=? WHERE ItemID=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getItemName());
            ps.setString(2, i.getItemType());
            ps.setString(3, i.getDescription());
            ps.setString(4, i.getLocation());
            ps.setDate(5, Date.valueOf(i.getDateReported()));
            ps.setString(6, i.getReportType());
            ps.setInt(7, i.getItemId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean markClaimed(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE LostFoundItems SET Status='Claimed' WHERE ItemID=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM LostFoundItems WHERE ItemID=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    /** status = null counts all items. */
    public int count(String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM LostFoundItems" + (status == null ? "" : " WHERE Status = ?");
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (status != null) ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); }
        }
    }
}
