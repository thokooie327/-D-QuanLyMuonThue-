package com.campus.quanlymuonthue.dao;

import com.campus.quanlymuonthue.database.DBConnection;
import com.campus.quanlymuonthue.model.NhatKy;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhatKyDAO {
    public List<NhatKy> layTatCa() throws SQLException {
        List<NhatKy> list = new ArrayList<>();
        String sql = "SELECT nk.*, COALESCE(nd.ho_ten, 'Hệ thống') AS ten_nd " +
                     "FROM nhat_ky_he_thong nk LEFT JOIN nguoi_dung nd ON nk.ma_nd = nd.ma_nd " +
                     "ORDER BY nk.ma_nk DESC LIMIT 200";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                NhatKy nk = new NhatKy();
                nk.setMaNk(rs.getInt("ma_nk"));
                nk.setMaNd(rs.getInt("ma_nd"));
                nk.setHoTenNguoiDung(rs.getString("ten_nd"));
                nk.setHanhDong(rs.getString("hanh_dong"));
                nk.setMoTa(rs.getString("mo_ta"));
                nk.setThoiGian(rs.getTimestamp("thoi_gian"));
                list.add(nk);
            }
        }
        return list;
    }
}
