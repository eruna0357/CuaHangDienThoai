
package com.mycompany.cuahangdienthoai.model;

import java.util.Objects;

/**
 * Thực thể Khách hàng ánh xạ bảng danh_sach_khach_hang.
 */
public class KhachHang {

    private String maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;
    private String diaChi;
    private String maDonMua;

    public KhachHang() {
    }

    public KhachHang(String maKhachHang, String tenKhachHang,
                     String soDienThoai, String diaChi, String maDonMua) {
        this.maKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.maDonMua = maDonMua;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public void setMaKhachHang(String maKhachHang) {
        this.maKhachHang = maKhachHang;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getMaDonMua() {
        return maDonMua;
    }

    public void setMaDonMua(String maDonMua) {
        this.maDonMua = maDonMua;
    }

    @Override
    public String toString() {
        return maKhachHang + " - " + tenKhachHang;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KhachHang)) return false;

        KhachHang other = (KhachHang) o;
        return Objects.equals(maKhachHang, other.maKhachHang);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(maKhachHang);
    }
}
   