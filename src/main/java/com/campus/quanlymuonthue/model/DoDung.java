package com.campus.quanlymuonthue.model;

public class DoDung {
    private int maDd;
    private int maChuSoHuu;
    private String tenChuSoHuu;
    private int maDm;
    private String tenDanhMuc;
    private String tenDoDung;
    private String moTa;
    private String hinhAnh;
    private String hinhThuc; // CHO_MUON | CHO_THUE
    private double giaThue;
    private String trangThai; // SAN_SANG | DANG_GIAO_DICH | DA_AN

    public int getMaDd() { return maDd; }
    public void setMaDd(int maDd) { this.maDd = maDd; }
    public int getMaChuSoHuu() { return maChuSoHuu; }
    public void setMaChuSoHuu(int maChuSoHuu) { this.maChuSoHuu = maChuSoHuu; }
    public String getTenChuSoHuu() { return tenChuSoHuu; }
    public void setTenChuSoHuu(String tenChuSoHuu) { this.tenChuSoHuu = tenChuSoHuu; }
    public int getMaDm() { return maDm; }
    public void setMaDm(int maDm) { this.maDm = maDm; }
    public String getTenDanhMuc() { return tenDanhMuc; }
    public void setTenDanhMuc(String tenDanhMuc) { this.tenDanhMuc = tenDanhMuc; }
    public String getTenDoDung() { return tenDoDung; }
    public void setTenDoDung(String tenDoDung) { this.tenDoDung = tenDoDung; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
    public String getHinhThuc() { return hinhThuc; }
    public void setHinhThuc(String hinhThuc) { this.hinhThuc = hinhThuc; }
    public double getGiaThue() { return giaThue; }
    public void setGiaThue(double giaThue) { this.giaThue = giaThue; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
