package com.campus.quanlymuonthue.dao;

import com.campus.quanlymuonthue.database.DBConnection;
import com.campus.quanlymuonthue.model.DanhMuc;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DanhMucDAO {
    public List<DanhMuc> layTatCa() throws SQLException {
        List<DanhMuc> list = new ArrayList<>();
        String sql = "SELECT * FROM danh_muc ORDER BY ma_dm ASC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new DanhMuc(rs.getInt("ma_dm"), rs.getString("ten_dm")));
            }
        }
        return list;
    }

    public boolean them(String tenDm) throws SQLException {
        String sql = "INSERT INTO danh_muc (ten_dm) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDm);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(int maDm, String tenDm) throws SQLException {
        String sql = "UPDATE danh_muc SET ten_dm = ? WHERE ma_dm = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDm);
            ps.setInt(2, maDm);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean xoa(int maDm) throws SQLException {
        String sql = "DELETE FROM danh_muc WHERE ma_dm = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDm);
            return ps.executeUpdate() > 0;
        }
    }
}
