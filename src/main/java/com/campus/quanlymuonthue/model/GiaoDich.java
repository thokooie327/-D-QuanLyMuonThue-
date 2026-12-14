package com.campus.quanlymuonthue.model;

import java.sql.Date;

public class GiaoDich {
    private int maGd;
    private int maDd;
    private String tenDoDung;
    private int maNguoiMuon;
    private String tenNguoiMuon;
    private String tenChuDo;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private Date ngayGiaHanDeXuat;
    private String trangThai;
    private String ghiChu;

    public int getMaGd() { return maGd; }
    public void setMaGd(int maGd) { this.maGd = maGd; }
    public int getMaDd() { return maDd; }
    public void setMaDd(int maDd) { this.maDd = maDd; }
    public String getTenDoDung() { return tenDoDung; }
    public void setTenDoDung(String tenDoDung) { this.tenDoDung = tenDoDung; }
    public int getMaNguoiMuon() { return maNguoiMuon; }
    public void setMaNguoiMuon(int maNguoiMuon) { this.maNguoiMuon = maNguoiMuon; }
    public String getTenNguoiMuon() { return tenNguoiMuon; }
    public void setTenNguoiMuon(String tenNguoiMuon) { this.tenNguoiMuon = tenNguoiMuon; }
    public String getTenChuDo() { return tenChuDo; }
    public void setTenChuDo(String tenChuDo) { this.tenChuDo = tenChuDo; }
    public Date getNgayBatDau() { return ngayBatDau; }
    public void setNgayBatDau(Date ngayBatDau) { this.ngayBatDau = ngayBatDau; }
    public Date getNgayKetThuc() { return ngayKetThuc; }
    public void setNgayKetThuc(Date ngayKetThuc) { this.ngayKetThuc = ngayKetThuc; }
    public Date getNgayGiaHanDeXuat() { return ngayGiaHanDeXuat; }
    public void setNgayGiaHanDeXuat(Date ngayGiaHanDeXuat) { this.ngayGiaHanDeXuat = ngayGiaHanDeXuat; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
}
