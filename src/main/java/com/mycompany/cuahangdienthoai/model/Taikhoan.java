package com.mycompany.cuahangdienthoai.model;

/**
 * Thực thể ánh xạ bảng {@code tai_khoan} kèm các hằng số phân quyền hệ thống.
 */
public class Taikhoan {

    public static final String QUYEN_ADMIN = "ADMIN";
    public static final String QUYEN_NHANVIEN = "NHANVIEN";

    public static final String PHAN_HE_KHACH_HANG = "KHACH_HANG";
    public static final String PHAN_HE_SAN_PHAM = "SAN_PHAM";
    public static final String PHAN_HE_KHO_HANG = "KHO_HANG";
    public static final String PHAN_HE_DON_NHAP = "DON_NHAP";
    public static final String PHAN_HE_DON_MUA = "DON_MUA";
    public static final String PHAN_HE_THONG_KE = "THONG_KE";
    public static final String PHAN_HE_HE_THONG = "HE_THONG";

    private int id;
    private String tenDangNhap;
    private String matKhau;
    private String hoTen;
    private String quyen;
    private String phanHe;

    public Taikhoan() {
    }

    public Taikhoan(int id, String tenDangNhap, String matKhau, String hoTen, String quyen, String phanHe) {
        this.id = id;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.quyen = quyen;
        this.phanHe = phanHe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getQuyen() {
        return quyen;
    }

    public void setQuyen(String quyen) {
        this.quyen = quyen;
    }

    public String getPhanHe() {
        return phanHe;
    }

    public void setPhanHe(String phanHe) {
        this.phanHe = phanHe;
    }

    public boolean isAdmin() {
        return QUYEN_ADMIN.equals(quyen);
    }

    public boolean coQuyenPhanHe(String phanHeCanMo) {
        if (isAdmin()) {
            return true;
        }
        return QUYEN_NHANVIEN.equals(quyen)
                && phanHeCanMo != null
                && phanHeCanMo.equals(phanHe);
    }

    public static String getTenPhanHeHienThi(String maPhanHe) {
        if (maPhanHe == null) {
            return "Chưa phân công";
        }
        return switch (maPhanHe) {
            case PHAN_HE_KHACH_HANG -> "Nhân viên khách hàng";
            case PHAN_HE_SAN_PHAM -> "Nhân viên sản phẩm";
            case PHAN_HE_KHO_HANG -> "Nhân viên kho hàng";
            case PHAN_HE_DON_NHAP -> "Nhân viên quản lý đơn nhập";
            case PHAN_HE_DON_MUA -> "Nhân viên quản lý đơn mua";
            default -> maPhanHe;
        };
    }

    public String getMoTaVaiTro() {
        if (isAdmin()) {
            return "Quản trị viên (Toàn quyền)";
        }
        return getTenPhanHeHienThi(phanHe);
    }

    @Override
    public String toString() {
        return tenDangNhap + " - " + hoTen + " (" + getMoTaVaiTro() + ")";
    }
}
