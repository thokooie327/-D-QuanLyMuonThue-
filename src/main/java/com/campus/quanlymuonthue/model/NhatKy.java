package com.campus.quanlymuonthue.model;

import java.sql.Timestamp;

public class NhatKy {
    private int maNk;
    private int maNd;
    private String hoTenNguoiDung;
    private String hanhDong;
    private String moTa;
    private Timestamp thoiGian;

    public int getMaNk() { return maNk; }
    public void setMaNk(int maNk) { this.maNk = maNk; }
    public int getMaNd() { return maNd; }
    public void setMaNd(int maNd) { this.maNd = maNd; }
    public String getHoTenNguoiDung() { return hoTenNguoiDung; }
    public void setHoTenNguoiDung(String hoTenNguoiDung) { this.hoTenNguoiDung = hoTenNguoiDung; }
    public String getHanhDong() { return hanhDong; }
    public void setHanhDong(String hanhDong) { this.hanhDong = hanhDong; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public Timestamp getThoiGian() { return thoiGian; }
    public void setThoiGian(Timestamp thoiGian) { this.thoiGian = thoiGian; }
}
