package com.mycompany.cuahangdienthoai.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Thực thể Sản phẩm ánh xạ bảng {@code danh_sach_san_pham}.
 */
public class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private BigDecimal donGia;

    public SanPham() {
    }

    public SanPham(String maSanPham, String tenSanPham, BigDecimal donGia) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.donGia = donGia;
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

    public BigDecimal getDonGia() {
        return donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
    }

    @Override
    public String toString() {
        return maSanPham + " - " + tenSanPham;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SanPham other)) return false;
        return Objects.equals(maSanPham, other.maSanPham);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(maSanPham);
    }
}
