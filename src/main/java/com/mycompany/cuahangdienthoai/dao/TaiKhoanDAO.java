package com.mycompany.cuahangdienthoai.dao;

import com.mycompany.cuahangdienthoai.model.Taikhoan;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import org.mindrot.jbcrypt.BCrypt;

/**
 * DAO thao tác bảng {@code tai_khoan}.
 */
public class TaiKhoanDAO {

    /**
     * Xác thực tên đăng nhập và mật khẩu bằng BCrypt.
     *
     * @return đối tượng {@link Taikhoan} (không giữ mật khẩu hash trong bộ nhớ) nếu hợp lệ, ngược lại {@code null}.
     */
    public Taikhoan dangNhap(String tenDangNhap, String matKhau) throws SQLException {
        String sql = """
            SELECT id, ten_dang_nhap, mat_khau, ho_ten, quyen, phan_he
            FROM tai_khoan
            WHERE ten_dang_nhap = ?
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String matKhauDaMaHoa = rs.getString("mat_khau");
                    if (matKhauDaMaHoa != null && BCrypt.checkpw(matKhau, matKhauDaMaHoa)) {
                        Taikhoan tk = new Taikhoan();
                        tk.setId(rs.getInt("id"));
                        tk.setTenDangNhap(rs.getString("ten_dang_nhap"));
                        tk.setMatKhau(null);
                        tk.setHoTen(rs.getString("ho_ten"));
                        tk.setQuyen(rs.getString("quyen"));
                        tk.setPhanHe(rs.getString("phan_he"));
                        return tk;
                    }
                }
            }
        }
        return null;
    }

    public boolean kiemTraTenDangNhap(String tenDangNhap) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return kiemTraTenDangNhap(conn, tenDangNhap);
        }
    }

    public boolean kiemTraTenDangNhap(Connection conn, String tenDangNhap) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tai_khoan WHERE ten_dang_nhap = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean themTaiKhoan(
            String tenDangNhap,
            String matKhau,
            String hoTen,
            String quyen,
            String phanHe
    ) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return themTaiKhoan(conn, tenDangNhap, matKhau, hoTen, quyen, phanHe);
        }
    }

    public boolean themTaiKhoan(
            Connection conn,
            String tenDangNhap,
            String matKhau,
            String hoTen,
            String quyen,
            String phanHe
    ) throws SQLException {
        if (tenDangNhap == null || tenDangNhap.isBlank()
                || matKhau == null || matKhau.isBlank()
                || hoTen == null || hoTen.isBlank()) {
            throw new IllegalArgumentException("Thông tin tài khoản không được để trống!");
        }
        if (!Taikhoan.QUYEN_ADMIN.equals(quyen) && !Taikhoan.QUYEN_NHANVIEN.equals(quyen)) {
            throw new IllegalArgumentException("Quyền tài khoản không hợp lệ!");
        }

        String sql = """
            INSERT INTO tai_khoan (ten_dang_nhap, mat_khau, ho_ten, quyen, phan_he)
            VALUES (?, ?, ?, ?, ?)
            """;
        String matKhauMaHoa = BCrypt.hashpw(matKhau, BCrypt.gensalt(10));

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap.trim());
            ps.setString(2, matKhauMaHoa);
            ps.setString(3, hoTen.trim());
            ps.setString(4, quyen);
            if (Taikhoan.QUYEN_ADMIN.equals(quyen) || phanHe == null || phanHe.isBlank()) {
                ps.setNull(5, Types.VARCHAR);
            } else {
                ps.setString(5, phanHe.trim());
            }
            return ps.executeUpdate() > 0;
        }
    }
}
