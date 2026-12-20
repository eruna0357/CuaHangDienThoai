package com.mycompany.cuahangdienthoai.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Thực thể Đơn nhập hàng ánh xạ bảng {@code don_nhap_hang}.
 */
public class DonNhap {
    private String maDonNhap;
    private String maSanPham;
    private int soLuong;
    private BigDecimal thanhTien;
    private LocalDate ngayNhapHang;

    public DonNhap() {
    }

    public DonNhap(String maDonNhap, String maSanPham, int soLuong,
                   BigDecimal thanhTien, LocalDate ngayNhapHang) {
        this.maDonNhap = maDonNhap;
        this.maSanPham = maSanPham;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
        this.ngayNhapHang = ngayNhapHang;
    }

    public String getMaDonNhap() {
        return maDonNhap;
    }

    public void setMaDonNhap(String maDonNhap) {
        this.maDonNhap = maDonNhap;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(BigDecimal thanhTien) {
        this.thanhTien = thanhTien;
    }

    public LocalDate getNgayNhapHang() {
        return ngayNhapHang;
    }

    public void setNgayNhapHang(LocalDate ngayNhapHang) {
        this.ngayNhapHang = ngayNhapHang;
    }

    @Override
    public String toString() {
        return maDonNhap + " (" + maSanPham + ", SL: " + soLuong + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DonNhap other)) return false;
        return Objects.equals(maDonNhap, other.maDonNhap);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(maDonNhap);
    }
}
