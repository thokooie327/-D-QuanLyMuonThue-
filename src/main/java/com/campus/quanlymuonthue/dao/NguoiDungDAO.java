package com.campus.quanlymuonthue.dao;

import com.campus.quanlymuonthue.database.DBConnection;
import com.campus.quanlymuonthue.model.NguoiDung;
import com.campus.quanlymuonthue.util.LogHelper;
import com.campus.quanlymuonthue.util.PasswordUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NguoiDungDAO {

    public NguoiDung dangNhap(String email, String matKhau) throws Exception {
        String sql = "SELECT * FROM nguoi_dung WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                if ("BI_KHOA".equals(rs.getString("trang_thai"))) {
                    throw new Exception("Tài khoản của bạn đã bị khóa bởi Quản trị viên!");
                }
                if (PasswordUtil.checkPassword(matKhau, rs.getString("mat_khau"))) {
                    NguoiDung nd = new NguoiDung();
                    nd.setMaNd(rs.getInt("ma_nd"));
                    nd.setMaSv(rs.getString("ma_sv"));
                    nd.setHoTen(rs.getString("ho_ten"));
                    nd.setEmail(rs.getString("email"));
                    nd.setSoDienThoai(rs.getString("so_dien_thoai"));
                    nd.setAnhDaiDien(rs.getString("anh_dai_dien"));
                    nd.setMaVaiTro(rs.getInt("ma_vai_tro"));
                    nd.setTrangThai(rs.getString("trang_thai"));
                    return nd;
                }
            }
        }
        return null;
    }

    public boolean dangKy(NguoiDung nd) throws SQLException {
        String sql = "INSERT INTO nguoi_dung (ma_sv, ho_ten, email, mat_khau, so_dien_thoai, ma_vai_tro) VALUES (?, ?, ?, ?, ?, 2)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nd.getMaSv());
            ps.setString(2, nd.getHoTen());
            ps.setString(3, nd.getEmail());
            ps.setString(4, PasswordUtil.hashPassword(nd.getMatKhau()));
            ps.setString(5, nd.getSoDienThoai());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean capNhatThongTin(NguoiDung nd) throws SQLException {
        String sql = "UPDATE nguoi_dung SET ho_ten = ?, so_dien_thoai = ?, anh_dai_dien = ? WHERE ma_nd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nd.getHoTen());
            ps.setString(2, nd.getSoDienThoai());
            ps.setString(3, nd.getAnhDaiDien());
            ps.setInt(4, nd.getMaNd());
            boolean ok = ps.executeUpdate() > 0;
            if (ok) LogHelper.ghiNhatKy("Cập nhật hồ sơ", "User ID=" + nd.getMaNd());
            return ok;
        }
    }

    public boolean doiMatKhau(int maNd, String matKhauCu, String matKhauMoi) throws Exception {
        String sqlCheck = "SELECT mat_khau FROM nguoi_dung WHERE ma_nd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlCheck)) {
            ps.setInt(1, maNd);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                if (!PasswordUtil.checkPassword(matKhauCu, rs.getString("mat_khau"))) {
                    throw new Exception("Mật khẩu cũ không chính xác!");
                }
            }
        }
        String sqlUpd = "UPDATE nguoi_dung SET mat_khau = ? WHERE ma_nd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlUpd)) {
            ps.setString(1, PasswordUtil.hashPassword(matKhauMoi));
            ps.setInt(2, maNd);
            boolean ok = ps.executeUpdate() > 0;
            if (ok) LogHelper.ghiNhatKy("Đổi mật khẩu", "User ID=" + maNd);
            return ok;
        }
    }

    public boolean capNhatTrangThaiVaQuyen(int maNd, String trangThai, int maVaiTro) throws SQLException {
        String sql = "UPDATE nguoi_dung SET trang_thai = ?, ma_vai_tro = ? WHERE ma_nd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThai);
            ps.setInt(2, maVaiTro);
            ps.setInt(3, maNd);
            boolean ok = ps.executeUpdate() > 0;
            if (ok) LogHelper.ghiNhatKy("Quản trị tài khoản", "User ID=" + maNd + " -> " + trangThai + ", role=" + maVaiTro);
            return ok;
        }
    }

    public List<NguoiDung> layTatCa() throws SQLException {
        List<NguoiDung> list = new ArrayList<>();
        String sql = "SELECT * FROM nguoi_dung ORDER BY ma_nd DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                NguoiDung nd = new NguoiDung();
                nd.setMaNd(rs.getInt("ma_nd"));
                nd.setMaSv(rs.getString("ma_sv"));
                nd.setHoTen(rs.getString("ho_ten"));
                nd.setEmail(rs.getString("email"));
                nd.setSoDienThoai(rs.getString("so_dien_thoai"));
                nd.setMaVaiTro(rs.getInt("ma_vai_tro"));
                nd.setTrangThai(rs.getString("trang_thai"));
                list.add(nd);
            }
        }
        return list;
    }
}
