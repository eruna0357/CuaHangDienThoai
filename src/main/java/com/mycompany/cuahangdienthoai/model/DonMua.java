package com.mycompany.cuahangdienthoai.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Thực thể Đơn khách mua hàng ánh xạ bảng {@code don_khach_mua_hang}.
 */
public class DonMua {
    private String maDonMua;
    private String maKhachHang;
    private String maSanPham;
    private int soLuong;
    private BigDecimal thanhTien;
    private LocalDate ngayMuaHang;

    public DonMua() {
    }

    public DonMua(String maDonMua, String maKhachHang, String maSanPham,
                  int soLuong, BigDecimal thanhTien, LocalDate ngayMuaHang) {
        this.maDonMua = maDonMua;
        this.maKhachHang = maKhachHang;
        this.maSanPham = maSanPham;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
        this.ngayMuaHang = ngayMuaHang;
    }

    public String getMaDonMua() {
        return maDonMua;
    }

    public void setMaDonMua(String maDonMua) {
        this.maDonMua = maDonMua;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public void setMaKhachHang(String maKhachHang) {
        this.maKhachHang = maKhachHang;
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

    public LocalDate getNgayMuaHang() {
        return ngayMuaHang;
    }

    public void setNgayMuaHang(LocalDate ngayMuaHang) {
        this.ngayMuaHang = ngayMuaHang;
    }

    @Override
    public String toString() {
        return maDonMua + " (" + maSanPham + ", SL: " + soLuong + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DonMua other)) return false;
        return Objects.equals(maDonMua, other.maDonMua);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(maDonMua);
    }
}
