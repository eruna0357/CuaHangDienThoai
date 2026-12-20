package com.mycompany.cuahangdienthoai.dao;

import com.mycompany.cuahangdienthoai.dao.GenericDAO;
import com.mycompany.cuahangdienthoai.model.DonNhap;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO thao tác bảng {@code don_nhap_hang}.
 */
public class DonNhapDAO implements GenericDAO<DonNhap, String> {

    private static final String SELECT_COLS =
            "`Mã đơn nhập`, `Mã sản phẩm`, `Số lượng`, `Thành tiền`, `Ngày nhập hàng`";

    @Override
    public List<DonNhap> findAll() throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `don_nhap_hang` ORDER BY `Ngày nhập hàng` DESC, `Mã đơn nhập`";
        List<DonNhap> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public Optional<DonNhap> findById(String maDonNhap) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return findById(con, maDonNhap);
        }
    }

    public Optional<DonNhap> findById(Connection con, String maDonNhap) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `don_nhap_hang` WHERE `Mã đơn nhập` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maDonNhap);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<DonNhap> search(String keyword) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `don_nhap_hang` "
                + "WHERE `Mã đơn nhập` LIKE ? OR `Mã sản phẩm` LIKE ? "
                + "ORDER BY `Ngày nhập hàng` DESC, `Mã đơn nhập`";
        List<DonNhap> list = new ArrayList<>();
        String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    @Override
    public boolean insert(DonNhap dn) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return insert(con, dn);
        }
    }

    public boolean insert(Connection con, DonNhap dn) throws SQLException {
        String sql = "INSERT INTO `don_nhap_hang` "
                + "(`Mã đơn nhập`, `Mã sản phẩm`, `Số lượng`, `Thành tiền`, `Ngày nhập hàng`) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dn.getMaDonNhap());
            ps.setString(2, dn.getMaSanPham());
            ps.setInt(3, dn.getSoLuong());
            ps.setBigDecimal(4, dn.getThanhTien());
            ps.setDate(5, Date.valueOf(dn.getNgayNhapHang()));
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(DonNhap dn) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return update(con, dn);
        }
    }

    public boolean update(Connection con, DonNhap dn) throws SQLException {
        String sql = "UPDATE `don_nhap_hang` "
                + "SET `Mã sản phẩm` = ?, `Số lượng` = ?, `Thành tiền` = ?, `Ngày nhập hàng` = ? "
                + "WHERE `Mã đơn nhập` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dn.getMaSanPham());
            ps.setInt(2, dn.getSoLuong());
            ps.setBigDecimal(3, dn.getThanhTien());
            ps.setDate(4, Date.valueOf(dn.getNgayNhapHang()));
            ps.setString(5, dn.getMaDonNhap());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String maDonNhap) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return delete(con, maDonNhap);
        }
    }

    public boolean delete(Connection con, String maDonNhap) throws SQLException {
        String sql = "DELETE FROM `don_nhap_hang` WHERE `Mã đơn nhập` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maDonNhap);
            return ps.executeUpdate() > 0;
        }
    }

    public BigDecimal getTongChiPhiNhap() throws SQLException {
        String sql = "SELECT COALESCE(SUM(`Thành tiền`), 0) FROM `don_nhap_hang`";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getBigDecimal(1) : BigDecimal.ZERO;
        }
    }

    private DonNhap mapRow(ResultSet rs) throws SQLException {
        Date sqlDate = rs.getDate("Ngày nhập hàng");
        return new DonNhap(
                rs.getString("Mã đơn nhập"),
                rs.getString("Mã sản phẩm"),
                rs.getInt("Số lượng"),
                rs.getBigDecimal("Thành tiền"),
                sqlDate == null ? null : sqlDate.toLocalDate()
        );
    }
}
