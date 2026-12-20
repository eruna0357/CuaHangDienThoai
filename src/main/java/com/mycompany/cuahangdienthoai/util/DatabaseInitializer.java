package com.mycompany.cuahangdienthoai.util;

import com.mycompany.cuahangdienthoai.dao.TaiKhoanDAO;
import com.mycompany.cuahangdienthoai.model.Taikhoan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Lớp khởi tạo toàn bộ Cơ sở dữ liệu, bảng, ràng buộc khóa chính/khóa ngoại
 * và dữ liệu mẫu tiếng Việt có dấu trực tiếp từ mã nguồn Java thông qua kết nối XAMPP.
 * <p>
 * Thiết kế khóa chính (PK) và khóa ngoại (FK) tối ưu cho 5 bảng nghiệp vụ:
 * <ul>
 *     <li>{@code danh_sach_san_pham}: PK {@code `Mã sản phẩm`}</li>
 *     <li>{@code kho_hang}: PK {@code `Mã sản phẩm`}, FK -> {@code danh_sach_san_pham(`Mã sản phẩm`)} (1-1)</li>
 *     <li>{@code danh_sach_khach_hang}: PK {@code `Mã khách hàng`}, UNIQUE {@code `Số điện thoại`}</li>
 *     <li>{@code don_khach_mua_hang}: PK {@code `Mã đơn mua`}, FK -> {@code danh_sach_khach_hang(`Mã khách hàng`)} (1-N),
 *         FK -> {@code danh_sach_san_pham(`Mã sản phẩm`)} (1-N)</li>
 *     <li>{@code don_nhap_hang}: PK {@code `Mã đơn nhập`}, FK -> {@code danh_sach_san_pham(`Mã sản phẩm`)} (1-N)</li>
 * </ul>
 * Lưu ý: Toàn bộ tên trường dữ liệu đều sử dụng tiếng Việt có dấu chuẩn UTF-8 ({@code utf8mb4_unicode_ci})
 * để hiển thị trực quan trên giao diện SQL (phpMyAdmin của XAMPP).
 */
public final class DatabaseInitializer {

    private DatabaseInitializer() {
    }

public static final String SQL_CREATE_TAI_KHOAN = """
    CREATE TABLE IF NOT EXISTS `tai_khoan` (
        `id` INT NOT NULL AUTO_INCREMENT,
        `ten_dang_nhap` VARCHAR(50) NOT NULL,
        `mat_khau` VARCHAR(255) NOT NULL,
        `ho_ten` VARCHAR(100) NOT NULL,
        `quyen` VARCHAR(20) NOT NULL DEFAULT 'NHANVIEN',
        `phan_he` VARCHAR(30) NULL,

        CONSTRAINT `pk_tai_khoan`
            PRIMARY KEY (`id`),

        CONSTRAINT `uq_tai_khoan_username`
            UNIQUE (`ten_dang_nhap`),

        CONSTRAINT `chk_tai_khoan_quyen`
            CHECK (`quyen` IN ('ADMIN', 'NHANVIEN')),

        CONSTRAINT `chk_tai_khoan_phan_he`
            CHECK (`phan_he` IS NULL OR `phan_he` IN ('KHACH_HANG', 'SAN_PHAM', 'KHO_HANG', 'DON_NHAP', 'DON_MUA'))

    ) ENGINE=InnoDB
      DEFAULT CHARSET=utf8mb4
      COLLATE=utf8mb4_unicode_ci
    """;

    /**
     * Trả về câu lệnh SQL tạo Database với bộ mã utf8mb4 hỗ trợ tiếng Việt có dấu.
     */
    public static String getCreateDatabaseSql() {
        return "CREATE DATABASE IF NOT EXISTS `" + DBConnection.getDatabaseName() + "` "
                + "CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
    }

    /**
     * Câu lệnh SQL tạo bảng Danh sách sản phẩm.
     */
    public static final String SQL_CREATE_SAN_PHAM = """
            CREATE TABLE IF NOT EXISTS `danh_sach_san_pham` (
                `Mã sản phẩm` VARCHAR(20) NOT NULL,
                `Tên sản phẩm` VARCHAR(150) NOT NULL,
                `Đơn giá` DECIMAL(15, 2) NOT NULL,
                CONSTRAINT `pk_san_pham` PRIMARY KEY (`Mã sản phẩm`),
                CONSTRAINT `chk_sp_dongia` CHECK (`Đơn giá` >= 0),
                INDEX `idx_sp_ten` (`Tên sản phẩm`)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
            """;

    /**
     * Câu lệnh SQL tạo bảng Kho hàng (quan hệ 1-1 với Sản phẩm).
     */
    public static final String SQL_CREATE_KHO_HANG = """
            CREATE TABLE IF NOT EXISTS `kho_hang` (
                `Mã sản phẩm` VARCHAR(20) NOT NULL,
                `Tên sản phẩm` VARCHAR(150) NOT NULL,
                `Số lượng` INT NOT NULL DEFAULT 0,
                CONSTRAINT `pk_kho_hang` PRIMARY KEY (`Mã sản phẩm`),
                CONSTRAINT `chk_kho_soluong` CHECK (`Số lượng` >= 0),
                CONSTRAINT `fk_kho_san_pham` FOREIGN KEY (`Mã sản phẩm`)
                    REFERENCES `danh_sach_san_pham`(`Mã sản phẩm`)
                    ON UPDATE CASCADE ON DELETE RESTRICT
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
            """;

    /**
     * Câu lệnh SQL tạo bảng Danh sách khách hàng.
     */
    public static final String SQL_CREATE_KHACH_HANG = """
            CREATE TABLE IF NOT EXISTS `danh_sach_khach_hang` (
                `Mã khách hàng` VARCHAR(20) NOT NULL,
                `Tên khách hàng` VARCHAR(100) NOT NULL,
                `Số điện thoại` VARCHAR(15) NOT NULL,
                `Địa chỉ` VARCHAR(255) NOT NULL,
                `Mã đơn mua` VARCHAR(20) NULL,
                CONSTRAINT `pk_khach_hang` PRIMARY KEY (`Mã khách hàng`),
                CONSTRAINT `uq_kh_sdt` UNIQUE (`Số điện thoại`),
                INDEX `idx_kh_ten` (`Tên khách hàng`),
                INDEX `idx_kh_madon` (`Mã đơn mua`)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
            """;

    /**
     * Câu lệnh SQL tạo bảng Đơn khách mua hàng (quan hệ 1-N với Khách hàng và Sản phẩm).
     */
    public static final String SQL_CREATE_DON_MUA = """
            CREATE TABLE IF NOT EXISTS `don_khach_mua_hang` (
                `Mã đơn mua` VARCHAR(20) NOT NULL,
                `Mã khách hàng` VARCHAR(20) NULL,
                `Mã sản phẩm` VARCHAR(20) NOT NULL,
                `Số lượng` INT NOT NULL,
                `Thành tiền` DECIMAL(15, 2) NOT NULL,
                `Ngày mua hàng` DATE NOT NULL,
                CONSTRAINT `pk_don_mua` PRIMARY KEY (`Mã đơn mua`),
                CONSTRAINT `chk_donmua_soluong` CHECK (`Số lượng` > 0),
                CONSTRAINT `chk_donmua_thanhtien` CHECK (`Thành tiền` >= 0),
                CONSTRAINT `fk_donmua_khach_hang` FOREIGN KEY (`Mã khách hàng`)
                    REFERENCES `danh_sach_khach_hang`(`Mã khách hàng`)
                    ON UPDATE CASCADE ON DELETE RESTRICT,
                CONSTRAINT `fk_donmua_san_pham` FOREIGN KEY (`Mã sản phẩm`)
                    REFERENCES `danh_sach_san_pham`(`Mã sản phẩm`)
                    ON UPDATE CASCADE ON DELETE RESTRICT,
                INDEX `idx_donmua_ngay` (`Ngày mua hàng`)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
            """;

    /**
     * Câu lệnh SQL tạo bảng Đơn nhập hàng (quan hệ 1-N với Sản phẩm).
     */
    public static final String SQL_CREATE_DON_NHAP = """
            CREATE TABLE IF NOT EXISTS `don_nhap_hang` (
                `Mã đơn nhập` VARCHAR(20) NOT NULL,
                `Mã sản phẩm` VARCHAR(20) NOT NULL,
                `Số lượng` INT NOT NULL,
                `Thành tiền` DECIMAL(15, 2) NOT NULL,
                `Ngày nhập hàng` DATE NOT NULL,
                CONSTRAINT `pk_don_nhap` PRIMARY KEY (`Mã đơn nhập`),
                CONSTRAINT `chk_donnhap_soluong` CHECK (`Số lượng` > 0),
                CONSTRAINT `chk_donnhap_thanhtien` CHECK (`Thành tiền` >= 0),
                CONSTRAINT `fk_donnhap_san_pham` FOREIGN KEY (`Mã sản phẩm`)
                    REFERENCES `danh_sach_san_pham`(`Mã sản phẩm`)
                    ON UPDATE CASCADE ON DELETE RESTRICT,
                INDEX `idx_donnhap_ngay` (`Ngày nhập hàng`)
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
            """;

    /**
     * Khởi tạo toàn bộ CSDL, 5 bảng và dữ liệu mẫu (nếu bảng sản phẩm đang trống).
     * Hàm này chạy tự động khi khởi động ứng dụng hoặc khi người dùng yêu cầu khởi tạo lại.
     */
    public static void initializeDatabase() throws SQLException {
        // Bước 1: Tạo database trên MySQL/MariaDB của XAMPP
        try (Connection serverCon = DBConnection.getServerConnection();
             Statement stmt = serverCon.createStatement()) {
            stmt.executeUpdate(getCreateDatabaseSql());
        }

        // Bước 2: Tạo 5 bảng theo thứ tự phụ thuộc khóa ngoại
        try (Connection dbCon = DBConnection.getConnection();
             Statement stmt = dbCon.createStatement()) {
            stmt.executeUpdate(SQL_CREATE_SAN_PHAM);
            stmt.executeUpdate(SQL_CREATE_KHO_HANG);
            stmt.executeUpdate(SQL_CREATE_KHACH_HANG);
            stmt.executeUpdate(SQL_CREATE_DON_MUA);
            stmt.executeUpdate(SQL_CREATE_DON_NHAP);
            stmt.executeUpdate(SQL_CREATE_TAI_KHOAN);
            ensureTaiKhoanPhanHeColumn(dbCon);

            // Bước 3: Chèn dữ liệu mẫu (10 bản ghi/bảng) nếu CSDL chưa có dữ liệu
            if (isTableEmpty(dbCon, "danh_sach_san_pham")) {
                seedSampleData(dbCon);
            }

            // Bước 4: Đảm bảo luôn có các tài khoản mẫu phân quyền (Admin + 5 nhân viên bộ phận)
            seedDefaultAccounts(dbCon);
        }
    }

    /**
     * Bổ sung cột {@code phan_he} nếu bảng {@code tai_khoan} được tạo từ phiên bản cũ chưa có cột này.
     */
    private static void ensureTaiKhoanPhanHeColumn(Connection con) throws SQLException {
        String checkSql = """
                SELECT COUNT(*)
                FROM INFORMATION_SCHEMA.COLUMNS
                WHERE TABLE_SCHEMA = DATABASE()
                  AND TABLE_NAME = 'tai_khoan'
                  AND COLUMN_NAME = 'phan_he'
                """;
        try (PreparedStatement ps = con.prepareStatement(checkSql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next() && rs.getInt(1) == 0) {
                try (Statement stmt = con.createStatement()) {
                    stmt.executeUpdate("ALTER TABLE `tai_khoan` ADD COLUMN `phan_he` VARCHAR(30) NULL AFTER `quyen`");
                    stmt.executeUpdate("""
                            ALTER TABLE `tai_khoan`
                            ADD CONSTRAINT `chk_tai_khoan_phan_he`
                            CHECK (`phan_he` IS NULL OR `phan_he` IN ('KHACH_HANG', 'SAN_PHAM', 'KHO_HANG', 'DON_NHAP', 'DON_MUA'))
                            """);
                }
            }
        }
    }

    /**
     * Khởi tạo các tài khoản mặc định cho Admin và 5 vị trí nhân viên nếu chưa tồn tại.
     */
    private static void seedDefaultAccounts(Connection con) throws SQLException {
        TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();
        String[][] accounts = {
            {"admin", "admin123", "Quản trị viên hệ thống", Taikhoan.QUYEN_ADMIN, null},
            {"nv_khachhang", "123456", "Nhân viên Khách hàng", Taikhoan.QUYEN_NHANVIEN, Taikhoan.PHAN_HE_KHACH_HANG},
            {"nv_sanpham", "123456", "Nhân viên Sản phẩm", Taikhoan.QUYEN_NHANVIEN, Taikhoan.PHAN_HE_SAN_PHAM},
            {"nv_khohang", "123456", "Nhân viên Kho hàng", Taikhoan.QUYEN_NHANVIEN, Taikhoan.PHAN_HE_KHO_HANG},
            {"nv_donnhap", "123456", "Nhân viên Quản lý đơn nhập", Taikhoan.QUYEN_NHANVIEN, Taikhoan.PHAN_HE_DON_NHAP},
            {"nv_donmua", "123456", "Nhân viên Quản lý đơn mua", Taikhoan.QUYEN_NHANVIEN, Taikhoan.PHAN_HE_DON_MUA}
        };
        for (String[] acc : accounts) {
            if (!taiKhoanDAO.kiemTraTenDangNhap(con, acc[0])) {
                taiKhoanDAO.themTaiKhoan(con, acc[0], acc[1], acc[2], acc[3], acc[4]);
            }
        }
    }

    private static boolean isTableEmpty(Connection con, String tableName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM `" + tableName + "`";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return !rs.next() || rs.getInt(1) == 0;
        }
    }

    /**
     * Nạp 10 bản ghi dữ liệu mẫu tiếng Việt có dấu cho mỗi bảng trong một giao dịch (transaction).
     */
    public static void seedSampleData(Connection con) throws SQLException {
        boolean oldAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);
        try {
            insertSampleSanPham(con);
            insertSampleKhoHang(con);
            insertSampleKhachHang(con);
            insertSampleDonMua(con);
            insertSampleDonNhap(con);
            con.commit();
        } catch (SQLException ex) {
            con.rollback();
            throw ex;
        } finally {
            con.setAutoCommit(oldAutoCommit);
        }
    }

    private static void insertSampleSanPham(Connection con) throws SQLException {
        String sql = "INSERT INTO `danh_sach_san_pham` (`Mã sản phẩm`, `Tên sản phẩm`, `Đơn giá`) VALUES (?, ?, ?)";
        Object[][] rows = {
                {"SP01", "iPhone 15 Pro Max 256GB Titan Tự Nhiên", 29990000},
                {"SP02", "iPhone 14 128GB Chính Hãng VN/A", 16490000},
                {"SP03", "Samsung Galaxy S24 Ultra 256GB Xám Titan", 27990000},
                {"SP04", "Samsung Galaxy A55 5G 128GB Xanh", 9490000},
                {"SP05", "Xiaomi 14 5G 256GB Đen", 19990000},
                {"SP06", "OPPO Reno11 F 5G 256GB Xanh Dương", 8490000},
                {"SP07", "Vivo V30e 5G 256GB Nâu Đỏ", 9290000},
                {"SP08", "Realme 12 Pro+ 5G 256GB Vàng Kem", 10990000},
                {"SP09", "iPhone 13 128GB Trắng Ngọc Trai", 13790000},
                {"SP10", "Samsung Galaxy Z Flip5 256GB Tím Nhạt", 17490000}
        };
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (Object[] r : rows) {
                ps.setString(1, (String) r[0]);
                ps.setString(2, (String) r[1]);
                ps.setDouble(3, ((Number) r[2]).doubleValue());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private static void insertSampleKhoHang(Connection con) throws SQLException {
        String sql = "INSERT INTO `kho_hang` (`Mã sản phẩm`, `Tên sản phẩm`, `Số lượng`) VALUES (?, ?, ?)";
        Object[][] rows = {
                {"SP01", "iPhone 15 Pro Max 256GB Titan Tự Nhiên", 18},
                {"SP02", "iPhone 14 128GB Chính Hãng VN/A", 25},
                {"SP03", "Samsung Galaxy S24 Ultra 256GB Xám Titan", 15},
                {"SP04", "Samsung Galaxy A55 5G 128GB Xanh", 30},
                {"SP05", "Xiaomi 14 5G 256GB Đen", 12},
                {"SP06", "OPPO Reno11 F 5G 256GB Xanh Dương", 22},
                {"SP07", "Vivo V30e 5G 256GB Nâu Đỏ", 16},
                {"SP08", "Realme 12 Pro+ 5G 256GB Vàng Kem", 14},
                {"SP09", "iPhone 13 128GB Trắng Ngọc Trai", 20},
                {"SP10", "Samsung Galaxy Z Flip5 256GB Tím Nhạt", 9}
        };
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (Object[] r : rows) {
                ps.setString(1, (String) r[0]);
                ps.setString(2, (String) r[1]);
                ps.setInt(3, (Integer) r[2]);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private static void insertSampleKhachHang(Connection con) throws SQLException {
        String sql = "INSERT INTO `danh_sach_khach_hang` "
                + "(`Mã khách hàng`, `Tên khách hàng`, `Số điện thoại`, `Địa chỉ`, `Mã đơn mua`) "
                + "VALUES (?, ?, ?, ?, ?)";
        String[][] rows = {
                {"KH01", "Nguyễn Văn An", "0912345601", "12 Nguyễn Trãi, Thanh Xuân, Hà Nội", "DM01"},
                {"KH02", "Trần Thị Bình", "0912345602", "45 Cầu Giấy, Cầu Giấy, Hà Nội", "DM02"},
                {"KH03", "Lê Hoàng Cường", "0912345603", "88 Giải Phóng, Hai Bà Trưng, Hà Nội", "DM03"},
                {"KH04", "Phạm Minh Dung", "0912345604", "102 Trần Phú, Hà Đông, Hà Nội", "DM04"},
                {"KH05", "Hoàng Tuấn Em", "0912345605", "27 Lê Lợi, Hải Châu, Đà Nẵng", "DM05"},
                {"KH06", "Vũ Ngọc Hà", "0912345606", "64 Nguyễn Huệ, Quận 1, TP. Hồ Chí Minh", "DM06"},
                {"KH07", "Đặng Quốc Khánh", "0912345607", "19 Quang Trung, Gò Vấp, TP. Hồ Chí Minh", "DM07"},
                {"KH08", "Bùi Thị Lan", "0912345608", "53 Lạch Tray, Ngô Quyền, Hải Phòng", "DM08"},
                {"KH09", "Đỗ Đức Mạnh", "0912345609", "71 Hùng Vương, TP. Huế", "DM09"},
                {"KH10", "Ngô Thanh Phương", "0912345610", "35 Cách Mạng Tháng Tám, Ninh Kiều, Cần Thơ", "DM10"}
        };
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (String[] r : rows) {
                ps.setString(1, r[0]);
                ps.setString(2, r[1]);
                ps.setString(3, r[2]);
                ps.setString(4, r[3]);
                ps.setString(5, r[4]);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private static void insertSampleDonMua(Connection con) throws SQLException {
        String sql = "INSERT INTO `don_khach_mua_hang` "
                + "(`Mã đơn mua`, `Mã khách hàng`, `Mã sản phẩm`, `Số lượng`, `Thành tiền`, `Ngày mua hàng`) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        Object[][] rows = {
                {"DM01", "KH01", "SP01", 1, 29990000, "2026-10-01"},
                {"DM02", "KH02", "SP02", 2, 32980000, "2026-10-02"},
                {"DM03", "KH03", "SP03", 1, 27990000, "2026-10-03"},
                {"DM04", "KH04", "SP04", 1, 9490000, "2026-10-05"},
                {"DM05", "KH05", "SP05", 1, 19990000, "2026-10-06"},
                {"DM06", "KH06", "SP06", 2, 16980000, "2026-10-08"},
                {"DM07", "KH07", "SP07", 1, 9290000, "2026-10-10"},
                {"DM08", "KH08", "SP08", 1, 10990000, "2026-10-12"},
                {"DM09", "KH09", "SP09", 1, 13790000, "2026-10-14"},
                {"DM10", "KH10", "SP10", 1, 17490000, "2026-10-15"}
        };
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (Object[] r : rows) {
                ps.setString(1, (String) r[0]);
                ps.setString(2, (String) r[1]);
                ps.setString(3, (String) r[2]);
                ps.setInt(4, (Integer) r[3]);
                ps.setDouble(5, ((Number) r[4]).doubleValue());
                ps.setDate(6, java.sql.Date.valueOf((String) r[5]));
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private static void insertSampleDonNhap(Connection con) throws SQLException {
        String sql = "INSERT INTO `don_nhap_hang` "
                + "(`Mã đơn nhập`, `Mã sản phẩm`, `Số lượng`, `Thành tiền`, `Ngày nhập hàng`) "
                + "VALUES (?, ?, ?, ?, ?)";
        Object[][] rows = {
                {"DN01", "SP01", 20, 520000000, "2026-09-15"},
                {"DN02", "SP02", 25, 350000000, "2026-09-16"},
                {"DN03", "SP03", 15, 360000000, "2026-09-18"},
                {"DN04", "SP04", 30, 240000000, "2026-09-20"},
                {"DN05", "SP05", 15, 255000000, "2026-09-21"},
                {"DN06", "SP06", 25, 175000000, "2026-09-22"},
                {"DN07", "SP07", 18, 135000000, "2026-09-24"},
                {"DN08", "SP08", 15, 138000000, "2026-09-25"},
                {"DN09", "SP09", 22, 264000000, "2026-09-26"},
                {"DN10", "SP10", 10, 145000000, "2026-09-28"}
        };
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (Object[] r : rows) {
                ps.setString(1, (String) r[0]);
                ps.setString(2, (String) r[1]);
                ps.setInt(3, (Integer) r[2]);
                ps.setDouble(4, ((Number) r[3]).doubleValue());
                ps.setDate(5, java.sql.Date.valueOf((String) r[4]));
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
