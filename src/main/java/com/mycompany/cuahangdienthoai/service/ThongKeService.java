package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Lớp dịch vụ thống kê tổng hợp bằng SQL (COUNT, SUM, GROUP BY) hiển thị trên giao diện.
 */
public class ThongKeService {

    public record TongQuan(
            int soSanPham,
            int tongTonKho,
            int soKhachHang,
            int soDonMua,
            BigDecimal tongDoanhThu,
            int soDonNhap,
            BigDecimal tongChiPhiNhap
    ) {
    }

    public record ThongKeSanPham(
            String maSanPham,
            String tenSanPham,
            int tonKho,
            int tongSoLuongBan,
            BigDecimal tongDoanhThu,
            int tongSoLuongNhap
    ) {
    }

    public TongQuan layTongQuan() throws SQLException {
        String sql = """
                SELECT
                    (SELECT COUNT(*) FROM `danh_sach_san_pham`) AS so_sp,
                    (SELECT COALESCE(SUM(`Số lượng`), 0) FROM `kho_hang`) AS tong_ton,
                    (SELECT COUNT(*) FROM `danh_sach_khach_hang`) AS so_kh,
                    (SELECT COUNT(*) FROM `don_khach_mua_hang`) AS so_dm,
                    (SELECT COALESCE(SUM(`Thành tiền`), 0) FROM `don_khach_mua_hang`) AS doanh_thu,
                    (SELECT COUNT(*) FROM `don_nhap_hang`) AS so_dn,
                    (SELECT COALESCE(SUM(`Thành tiền`), 0) FROM `don_nhap_hang`) AS chi_phi
                """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new TongQuan(
                        rs.getInt("so_sp"),
                        rs.getInt("tong_ton"),
                        rs.getInt("so_kh"),
                        rs.getInt("so_dm"),
                        rs.getBigDecimal("doanh_thu"),
                        rs.getInt("so_dn"),
                        rs.getBigDecimal("chi_phi")
                );
            }
        }
        return new TongQuan(0, 0, 0, 0, BigDecimal.ZERO, 0, BigDecimal.ZERO);
    }

    public List<ThongKeSanPham> thongKeTheoSanPham() throws SQLException {
        String sql = """
                SELECT
                    sp.`Mã sản phẩm`,
                    sp.`Tên sản phẩm`,
                    COALESCE(kh.`Số lượng`, 0) AS ton_kho,
                    COALESCE(dm.tong_ban, 0) AS tong_ban,
                    COALESCE(dm.doanh_thu, 0) AS doanh_thu,
                    COALESCE(dn.tong_nhap, 0) AS tong_nhap
                FROM `danh_sach_san_pham` sp
                LEFT JOIN `kho_hang` kh ON sp.`Mã sản phẩm` = kh.`Mã sản phẩm`
                LEFT JOIN (
                    SELECT `Mã sản phẩm`, SUM(`Số lượng`) AS tong_ban, SUM(`Thành tiền`) AS doanh_thu
                    FROM `don_khach_mua_hang`
                    GROUP BY `Mã sản phẩm`
                ) dm ON sp.`Mã sản phẩm` = dm.`Mã sản phẩm`
                LEFT JOIN (
                    SELECT `Mã sản phẩm`, SUM(`Số lượng`) AS tong_nhap
                    FROM `don_nhap_hang`
                    GROUP BY `Mã sản phẩm`
                ) dn ON sp.`Mã sản phẩm` = dn.`Mã sản phẩm`
                ORDER BY doanh_thu DESC, sp.`Mã sản phẩm`
                """;
        List<ThongKeSanPham> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new ThongKeSanPham(
                        rs.getString("Mã sản phẩm"),
                        rs.getString("Tên sản phẩm"),
                        rs.getInt("ton_kho"),
                        rs.getInt("tong_ban"),
                        rs.getBigDecimal("doanh_thu"),
                        rs.getInt("tong_nhap")
                ));
            }
        }
        return list;
    }
}
