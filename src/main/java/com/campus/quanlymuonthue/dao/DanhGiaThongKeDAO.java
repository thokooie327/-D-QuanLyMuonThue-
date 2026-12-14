package com.campus.quanlymuonthue.dao;

import com.campus.quanlymuonthue.database.DBConnection;
import com.campus.quanlymuonthue.model.DanhGia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DanhGiaThongKeDAO {

    public boolean themDanhGia(int maGd, int maDd, int maNguoiDanhGia, int soSao, String nhanXet) throws SQLException {
        String sql = "INSERT INTO danh_gia (ma_gd, ma_dd, ma_nguoi_danh_gia, so_sao, nhan_xet) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGd);
            ps.setInt(2, maDd);
            ps.setInt(3, maNguoiDanhGia);
            ps.setInt(4, soSao);
            ps.setString(5, nhanXet);
            return ps.executeUpdate() > 0;
        }
    }

    public List<DanhGia> layDanhGiaTheoDoDung(int maDd) throws SQLException {
        List<DanhGia> list = new ArrayList<>();
        String sql = "SELECT dg.*, nd.ho_ten FROM danh_gia dg " +
                     "JOIN nguoi_dung nd ON dg.ma_nguoi_danh_gia = nd.ma_nd " +
                     "WHERE dg.ma_dd = ? ORDER BY dg.ma_dg DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDd);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DanhGia dg = new DanhGia();
                dg.setMaDg(rs.getInt("ma_dg"));
                dg.setMaGd(rs.getInt("ma_gd"));
                dg.setMaDd(rs.getInt("ma_dd"));
                dg.setTenNguoiDanhGia(rs.getString("ho_ten"));
                dg.setSoSao(rs.getInt("so_sao"));
                dg.setNhanXet(rs.getString("nhan_xet"));
                dg.setNgayDanhGia(rs.getTimestamp("ngay_danh_gia"));
                list.add(dg);
            }
        }
        return list;
    }

    // Trả về mảng [Tổng đồ dùng, Tổng giao dịch, Đang mượn, Quá hạn]
    public int[] layThongKeTongQuan() throws SQLException {
        String sql = "SELECT " +
            "(SELECT COUNT(*) FROM do_dung WHERE trang_thai != 'DA_AN'), " +
            "(SELECT COUNT(*) FROM giao_dich), " +
            "(SELECT COUNT(*) FROM giao_dich WHERE trang_thai = 'DANG_MUON'), " +
            "(SELECT COUNT(*) FROM giao_dich WHERE trang_thai = 'QUA_HAN')";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return new int[]{rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getInt(4)};
            }
        }
        return new int[]{0, 0, 0, 0};
    }

    public List<Object[]> layTopDoDungNhieuLuot() throws SQLException {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT dd.ten_do_dung, dd.hinh_thuc, COUNT(gd.ma_gd) AS so_luot " +
                     "FROM giao_dich gd JOIN do_dung dd ON gd.ma_dd = dd.ma_dd " +
                     "WHERE gd.trang_thai IN ('DA_DUYET', 'DANG_MUON', 'CHO_GIA_HAN', 'QUA_HAN', 'HOAN_THANH') " +
                     "GROUP BY dd.ma_dd, dd.ten_do_dung, dd.hinh_thuc " +
                     "ORDER BY so_luot DESC LIMIT 10";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Object[]{rs.getString(1), rs.getString(2), rs.getInt(3)});
            }
        }
        return list;
    }
}
