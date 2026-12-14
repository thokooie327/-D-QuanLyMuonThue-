package com.campus.quanlymuonthue.util;

import com.campus.quanlymuonthue.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Types;

public class LogHelper {
    public static void ghiNhatKy(String hanhDong, String moTa) {
        String sql = "INSERT INTO nhat_ky_he_thong (ma_nd, hanh_dong, mo_ta) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (SessionManager.currentUser != null) {
                ps.setInt(1, SessionManager.currentUser.getMaNd());
            } else {
                ps.setNull(1, Types.INTEGER);
            }
            ps.setString(2, hanhDong);
            ps.setString(3, moTa);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
