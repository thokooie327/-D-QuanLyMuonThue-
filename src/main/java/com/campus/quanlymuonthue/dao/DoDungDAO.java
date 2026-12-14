package com.campus.quanlymuonthue.dao;

import com.campus.quanlymuonthue.database.DBConnection;
import com.campus.quanlymuonthue.model.DoDung;
import com.campus.quanlymuonthue.util.LogHelper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoDungDAO {

    public boolean themDoDung(DoDung dd) throws SQLException {
        String sql = "INSERT INTO do_dung (ma_chu_so_huu, ma_dm, ten_do_dung, mo_ta, hinh_anh, hinh_thuc, gia_thue) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dd.getMaChuSoHuu());
            ps.setInt(2, dd.getMaDm());
            ps.setString(3, dd.getTenDoDung());
            ps.setString(4, dd.getMoTa());
            ps.setString(5, dd.getHinhAnh());
            ps.setString(6, dd.getHinhThuc());
            ps.setDouble(7, dd.getGiaThue());
            boolean ok = ps.executeUpdate() > 0;
            if (ok) LogHelper.ghiNhatKy("Thêm đồ dùng", dd.getTenDoDung());
            return ok;
        }
    }

    public boolean capNhatDoDung(DoDung dd) throws SQLException {
        String sql = "UPDATE do_dung SET ma_dm=?, ten_do_dung=?, mo_ta=?, hinh_anh=?, hinh_thuc=?, gia_thue=?, trang_thai=? WHERE ma_dd=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dd.getMaDm());
            ps.setString(2, dd.getTenDoDung());
            ps.setString(3, dd.getMoTa());
            ps.setString(4, dd.getHinhAnh());
            ps.setString(5, dd.getHinhThuc());
            ps.setDouble(6, dd.getGiaThue());
            ps.setString(7, dd.getTrangThai());
            ps.setInt(8, dd.getMaDd());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean anDoDung(int maDd) throws SQLException {
        String sql = "UPDATE do_dung SET trang_thai = 'DA_AN' WHERE ma_dd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDd);
            return ps.executeUpdate() > 0;
        }
    }

    public List<DoDung> layDoDungCuaToi(int maChuSoHuu) throws SQLException {
        List<DoDung> list = new ArrayList<>();
        String sql = "SELECT dd.*, dm.ten_dm, nd.ho_ten AS ten_chu FROM do_dung dd " +
                     "JOIN danh_muc dm ON dd.ma_dm = dm.ma_dm " +
                     "JOIN nguoi_dung nd ON dd.ma_chu_so_huu = nd.ma_nd " +
                     "WHERE dd.ma_chu_so_huu = ? ORDER BY dd.ma_dd DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maChuSoHuu);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<DoDung> timKiemVaLoc(String tuKhoa, int maDm, String hinhThuc, Double giaToiDa, boolean chiSanSang) throws SQLException {
        List<DoDung> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT dd.*, dm.ten_dm, nd.ho_ten AS ten_chu FROM do_dung dd " +
            "JOIN danh_muc dm ON dd.ma_dm = dm.ma_dm " +
            "JOIN nguoi_dung nd ON dd.ma_chu_so_huu = nd.ma_nd " +
            "WHERE dd.trang_thai != 'DA_AN' "
        );
        List<Object> params = new ArrayList<>();

        if (tuKhoa != null && !tuKhoa.trim().isEmpty()) {
            sql.append("AND dd.ten_do_dung LIKE ? ");
            params.add("%" + tuKhoa.trim() + "%");
        }
        if (maDm > 0) {
            sql.append("AND dd.ma_dm = ? ");
            params.add(maDm);
        }
        if (hinhThuc != null && !hinhThuc.equals("TAT_CA")) {
            sql.append("AND dd.hinh_thuc = ? ");
            params.add(hinhThuc);
        }
        if (giaToiDa != null && giaToiDa >= 0) {
            sql.append("AND dd.gia_thue <= ? ");
            params.add(giaToiDa);
        }
        if (chiSanSang) {
            sql.append("AND dd.trang_thai = 'SAN_SANG' ");
        }
        sql.append("ORDER BY dd.ma_dd DESC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private DoDung mapRow(ResultSet rs) throws SQLException {
        DoDung dd = new DoDung();
        dd.setMaDd(rs.getInt("ma_dd"));
        dd.setMaChuSoHuu(rs.getInt("ma_chu_so_huu"));
        dd.setTenChuSoHuu(rs.getString("ten_chu"));
        dd.setMaDm(rs.getInt("ma_dm"));
        dd.setTenDanhMuc(rs.getString("ten_dm"));
        dd.setTenDoDung(rs.getString("ten_do_dung"));
        dd.setMoTa(rs.getString("mo_ta"));
        dd.setHinhAnh(rs.getString("hinh_anh"));
        dd.setHinhThuc(rs.getString("hinh_thuc"));
        dd.setGiaThue(rs.getDouble("gia_thue"));
        dd.setTrangThai(rs.getString("trang_thai"));
        return dd;
    }
}
