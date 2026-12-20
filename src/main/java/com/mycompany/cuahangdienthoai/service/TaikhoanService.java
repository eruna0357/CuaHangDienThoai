package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.dao.TaiKhoanDAO;
import com.mycompany.cuahangdienthoai.model.Taikhoan;
import java.sql.SQLException;
import java.util.Set;

/**
 * Lớp nghiệp vụ xử lý xác thực và kiểm tra phân quyền tài khoản khi đăng nhập.
 */
public class TaikhoanService {

    private static final Set<String> VALID_PHAN_HE = Set.of(
        Taikhoan.PHAN_HE_KHACH_HANG,
        Taikhoan.PHAN_HE_SAN_PHAM,
        Taikhoan.PHAN_HE_KHO_HANG,
        Taikhoan.PHAN_HE_DON_NHAP,
        Taikhoan.PHAN_HE_DON_MUA
    );

    private final TaiKhoanDAO taiKhoanDAO;

    public TaikhoanService() {
        this.taiKhoanDAO = new TaiKhoanDAO();
    }

    /**
     * Đăng nhập kèm đối chiếu vai trò và phân hệ nhân viên được chọn trên màn hình.
     */
    public Taikhoan dangNhap(
            String tenDangNhap,
            String matKhau,
            String quyenChon,
            String phanHeChon
    ) throws SQLException {
        if (tenDangNhap == null || tenDangNhap.isBlank()
                || matKhau == null || matKhau.isBlank()) {
            throw new IllegalArgumentException("Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
        }

        if (!Taikhoan.QUYEN_ADMIN.equals(quyenChon) && !Taikhoan.QUYEN_NHANVIEN.equals(quyenChon)) {
            throw new IllegalArgumentException("Vui lòng chọn vai trò đăng nhập hợp lệ (Admin hoặc Nhân viên)!");
        }

        if (Taikhoan.QUYEN_NHANVIEN.equals(quyenChon)
                && (phanHeChon == null || !VALID_PHAN_HE.contains(phanHeChon))) {
            throw new IllegalArgumentException("Vui lòng chọn bộ phận nhân viên hợp lệ!");
        }

        Taikhoan tk = taiKhoanDAO.dangNhap(tenDangNhap.trim(), matKhau);
        if (tk == null) {
            return null;
        }

        if (!quyenChon.equals(tk.getQuyen())) {
            throw new IllegalArgumentException(
                "Tài khoản '" + tk.getTenDangNhap() + "' không có quyền đăng nhập với vai trò "
                + (Taikhoan.QUYEN_ADMIN.equals(quyenChon) ? "Admin" : "Nhân viên") + "!"
            );
        }

        if (Taikhoan.QUYEN_NHANVIEN.equals(quyenChon) && !phanHeChon.equals(tk.getPhanHe())) {
            throw new IllegalArgumentException(
                "Tài khoản '" + tk.getTenDangNhap() + "' chỉ được phân quyền cho mục: "
                + Taikhoan.getTenPhanHeHienThi(tk.getPhanHe()) + "!"
            );
        }

        return tk;
    }

    public boolean kiemTraTenDangNhap(String tenDangNhap) throws SQLException {
        if (tenDangNhap == null || tenDangNhap.isBlank()) {
            throw new IllegalArgumentException("Tên đăng nhập không được để trống!");
        }
        return taiKhoanDAO.kiemTraTenDangNhap(tenDangNhap.trim());
    }
}
