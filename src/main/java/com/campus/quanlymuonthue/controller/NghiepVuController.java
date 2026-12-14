package com.campus.quanlymuonthue.controller;

import com.campus.quanlymuonthue.dao.*;
import com.campus.quanlymuonthue.model.*;
import java.sql.Date;

public class NghiepVuController {
    private final NguoiDungDAO ndDao = new NguoiDungDAO();
    private final DoDungDAO ddDao = new DoDungDAO();
    private final GiaoDichDAO gdDao = new GiaoDichDAO();

    public void dangKySinhVien(NguoiDung nd, String xacNhanMk) throws Exception {
        if (nd.getMaSv().isEmpty() || nd.getHoTen().isEmpty() || nd.getEmail().isEmpty() || nd.getMatKhau().isEmpty()) {
            throw new Exception("Vui lòng nhập đầy đủ các trường bắt buộc!");
        }
        if (!nd.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new Exception("Định dạng email không hợp lệ!");
        }
        if (nd.getMatKhau().length() < 6) {
            throw new Exception("Mật khẩu phải có từ 6 ký tự trở lên!");
        }
        if (!nd.getMatKhau().equals(xacNhanMk)) {
            throw new Exception("Mật khẩu xác nhận không khớp!");
        }
        ndDao.dangKy(nd);
    }

    public void luuDoDung(DoDung dd, boolean isNew) throws Exception {
        if (dd.getTenDoDung() == null || dd.getTenDoDung().trim().isEmpty()) {
            throw new Exception("Tên đồ dùng không được để trống!");
        }
        if ("CHO_THUE".equals(dd.getHinhThuc()) && dd.getGiaThue() <= 0) {
            throw new Exception("Hình thức CHO THUÊ phải nhập giá thuê lớn hơn 0!");
        }
        if ("CHO_MUON".equals(dd.getHinhThuc())) {
            dd.setGiaThue(0);
        }
        if (isNew) ddDao.themDoDung(dd);
        else ddDao.capNhatDoDung(dd);
    }

    public void taoYeuCauMuonThue(DoDung dd, int maNguoiMuon, String strTuNgay, String strDenNgay, String ghiChu) throws Exception {
        if (dd.getMaChuSoHuu() == maNguoiMuon) {
            throw new Exception("Bạn không thể tự mượn/thuê đồ dùng do chính mình đăng!");
        }
        Date tuNgay, denNgay;
        try {
            tuNgay = Date.valueOf(strTuNgay.trim());
            denNgay = Date.valueOf(strDenNgay.trim());
        } catch (IllegalArgumentException e) {
            throw new Exception("Ngày không đúng định dạng yyyy-MM-dd (Ví dụ: 2026-12-20)!");
        }
        if (denNgay.before(tuNgay)) {
            throw new Exception("Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu!");
        }
        gdDao.guiYeuCau(dd.getMaDd(), maNguoiMuon, tuNgay, denNgay, ghiChu);
    }
}
