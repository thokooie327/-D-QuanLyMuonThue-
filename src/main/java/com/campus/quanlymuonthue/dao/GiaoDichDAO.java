package com.campus.quanlymuonthue.dao;

import com.campus.quanlymuonthue.database.DBConnection;
import com.campus.quanlymuonthue.model.GiaoDich;
import com.campus.quanlymuonthue.util.LogHelper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GiaoDichDAO {

    public boolean kiemTraTrungLich(int maDd, Date tuNgay, Date denNgay) throws SQLException {
        String sql = "SELECT COUNT(*) FROM giao_dich WHERE ma_dd = ? " +
                     "AND trang_thai IN ('DA_DUYET', 'DANG_MUON', 'CHO_GIA_HAN', 'QUA_HAN') " +
                     "AND NOT (ngay_ket_thuc < ? OR ngay_bat_dau > ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDd);
            ps.setDate(2, tuNgay);
            ps.setDate(3, denNgay);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }

    public boolean guiYeuCau(int maDd, int maNguoiMuon, Date tuNgay, Date denNgay, String ghiChu) throws Exception {
        if (kiemTraTrungLich(maDd, tuNgay, denNgay)) {
            throw new Exception("Đồ dùng đã có người đặt trong khoảng thời gian này!");
        }
        String sql = "INSERT INTO giao_dich (ma_dd, ma_nguoi_muon, ngay_bat_dau, ngay_ket_thuc, ghi_chu) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDd);
            ps.setInt(2, maNguoiMuon);
            ps.setDate(3, tuNgay);
            ps.setDate(4, denNgay);
            ps.setString(5, ghiChu);
            boolean ok = ps.executeUpdate() > 0;
            if (ok) LogHelper.ghiNhatKy("Gửi yêu cầu mượn/thuê", "Đồ dùng ID=" + maDd);
            return ok;
        }
    }

    public boolean capNhatTrangThaiGiaoDich(int maGd, int maDd, String trangThaiGd, String trangThaiDoDung) throws SQLException {
        String sqlGd = "UPDATE giao_dich SET trang_thai = ? WHERE ma_gd = ?";
        String sqlDd = "UPDATE do_dung SET trang_thai = ? WHERE ma_dd = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps1 = conn.prepareStatement(sqlGd);
                 PreparedStatement ps2 = conn.prepareStatement(sqlDd)) {
                ps1.setString(1, trangThaiGd);
                ps1.setInt(2, maGd);
                ps1.executeUpdate();

                if (trangThaiDoDung != null) {
                    ps2.setString(1, trangThaiDoDung);
                    ps2.setInt(2, maDd);
                    ps2.executeUpdate();
                }
                conn.commit();
                LogHelper.ghiNhatKy("Cập nhật giao dịch", "GD #" + maGd + " -> " + trangThaiGd);
                return true;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public boolean xinGiaHan(int maGd, Date ngayGiaHanMoi) throws SQLException {
        String sql = "UPDATE giao_dich SET ngay_gia_han_de_xuat = ?, trang_thai = 'CHO_GIA_HAN' WHERE ma_gd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, ngayGiaHanMoi);
            ps.setInt(2, maGd);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean duyetGiaHan(int maGd, boolean chapNhan) throws SQLException {
        String sql = chapNhan
            ? "UPDATE giao_dich SET ngay_ket_thuc = ngay_gia_han_de_xuat, ngay_gia_han_de_xuat = NULL, trang_thai = 'DANG_MUON' WHERE ma_gd = ?"
            : "UPDATE giao_dich SET ngay_gia_han_de_xuat = NULL, trang_thai = 'DANG_MUON' WHERE ma_gd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGd);
            return ps.executeUpdate() > 0;
        }
    }

    public void capNhatQuaHan() throws SQLException {
        String sql = "UPDATE giao_dich SET trang_thai = 'QUA_HAN' " +
                     "WHERE trang_thai IN ('DANG_MUON', 'CHO_GIA_HAN') AND ngay_ket_thuc < CURDATE()";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }

    // Danh sách giao dịch của người đi mượn/thuê (Module 2 & 4)
    public List<GiaoDich> layGiaoDichNguoiMuon(int maNguoiMuon) throws SQLException {
        String sql = "SELECT gd.*, dd.ten_do_dung, chu.ho_ten AS ten_chu, muon.ho_ten AS ten_muon " +
                     "FROM giao_dich gd " +
                     "JOIN do_dung dd ON gd.ma_dd = dd.ma_dd " +
                     "JOIN nguoi_dung chu ON dd.ma_chu_so_huu = chu.ma_nd " +
                     "JOIN nguoi_dung muon ON gd.ma_nguoi_muon = muon.ma_nd " +
                     "WHERE gd.ma_nguoi_muon = ? ORDER BY gd.ma_gd DESC";
        return truyVanDanhSach(sql, maNguoiMuon);
    }

    // Danh sách yêu cầu người khác gửi tới đồ dùng của tôi (Module 4)
    public List<GiaoDich> layYeuCauChoChuDo(int maChuSoHuu) throws SQLException {
        String sql = "SELECT gd.*, dd.ten_do_dung, chu.ho_ten AS ten_chu, muon.ho_ten AS ten_muon " +
                     "FROM giao_dich gd " +
                     "JOIN do_dung dd ON gd.ma_dd = dd.ma_dd " +
                     "JOIN nguoi_dung chu ON dd.ma_chu_so_huu = chu.ma_nd " +
                     "JOIN nguoi_dung muon ON gd.ma_nguoi_muon = muon.ma_nd " +
                     "WHERE dd.ma_chu_so_huu = ? ORDER BY gd.ma_gd DESC";
        return truyVanDanhSach(sql, maChuSoHuu);
    }

    private List<GiaoDich> truyVanDanhSach(String sql, int id) throws SQLException {
        List<GiaoDich> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                GiaoDich gd = new GiaoDich();
                gd.setMaGd(rs.getInt("ma_gd"));
                gd.setMaDd(rs.getInt("ma_dd"));
                gd.setTenDoDung(rs.getString("ten_do_dung"));
                gd.setMaNguoiMuon(rs.getInt("ma_nguoi_muon"));
                gd.setTenNguoiMuon(rs.getString("ten_muon"));
                gd.setTenChuDo(rs.getString("ten_chu"));
                gd.setNgayBatDau(rs.getDate("ngay_bat_dau"));
                gd.setNgayKetThuc(rs.getDate("ngay_ket_thuc"));
                gd.setNgayGiaHanDeXuat(rs.getDate("ngay_gia_han_de_xuat"));
                gd.setTrangThai(rs.getString("trang_thai"));
                gd.setGhiChu(rs.getString("ghi_chu"));
                list.add(gd);
            }
        }
        return list;
    }
}
