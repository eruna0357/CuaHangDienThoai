package com.mycompany.cuahangdienthoai.model;

import java.util.Objects;

/**
 * Thực thể Kho hàng ánh xạ bảng {@code kho_hang} .
 */
public class KhoHang {
    private String maSanPham;
    private String tenSanPham;
    private int soLuong;

    public KhoHang() {
    }

    public KhoHang(String maSanPham, String tenSanPham, int soLuong) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.soLuong = soLuong;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    @Override
    public String toString() {
        return maSanPham + " - " + tenSanPham + " (Tồn: " + soLuong + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KhoHang other)) return false;
        return Objects.equals(maSanPham, other.maSanPham);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(maSanPham);
    }
}
