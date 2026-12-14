package com.campus.quanlymuonthue.model;

import java.sql.Timestamp;

public class DanhGia {
    private int maDg;
    private int maGd;
    private int maDd;
    private int maNguoiDanhGia;
    private String tenNguoiDanhGia;
    private int soSao;
    private String nhanXet;
    private Timestamp ngayDanhGia;

    public int getMaDg() { return maDg; }
    public void setMaDg(int maDg) { this.maDg = maDg; }
    public int getMaGd() { return maGd; }
    public void setMaGd(int maGd) { this.maGd = maGd; }
    public int getMaDd() { return maDd; }
    public void setMaDd(int maDd) { this.maDd = maDd; }
    public int getMaNguoiDanhGia() { return maNguoiDanhGia; }
    public void setMaNguoiDanhGia(int maNguoiDanhGia) { this.maNguoiDanhGia = maNguoiDanhGia; }
    public String getTenNguoiDanhGia() { return tenNguoiDanhGia; }
    public void setTenNguoiDanhGia(String tenNguoiDanhGia) { this.tenNguoiDanhGia = tenNguoiDanhGia; }
    public int getSoSao() { return soSao; }
    public void setSoSao(int soSao) { this.soSao = soSao; }
    public String getNhanXet() { return nhanXet; }
    public void setNhanXet(String nhanXet) { this.nhanXet = nhanXet; }
    public Timestamp getNgayDanhGia() { return ngayDanhGia; }
    public void setNgayDanhGia(Timestamp ngayDanhGia) { this.ngayDanhGia = ngayDanhGia; }
}
