package com.mycompany.cuahangdienthoai.dao;

import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO thao tác bảng {@code danh_sach_san_pham}.
 */
public class SanPhamDAO implements GenericDAO<SanPham, String> {

    private static final String SELECT_COLS = "`Mã sản phẩm`, `Tên sản phẩm`, `Đơn giá`";

    @Override
    public List<SanPham> findAll() throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_san_pham` ORDER BY `Mã sản phẩm`";
        List<SanPham> list = new ArrayList<>();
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
    public Optional<SanPham> findById(String maSanPham) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_san_pham` WHERE `Mã sản phẩm` = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maSanPham);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<SanPham> findById(Connection con, String maSanPham) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_san_pham` WHERE `Mã sản phẩm` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maSanPham);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<SanPham> search(String keyword) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_san_pham` "
                + "WHERE `Mã sản phẩm` LIKE ? OR `Tên sản phẩm` LIKE ? ORDER BY `Mã sản phẩm`";
        List<SanPham> list = new ArrayList<>();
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
    public boolean insert(SanPham sp) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return insert(con, sp);
        }
    }

    public boolean insert(Connection con, SanPham sp) throws SQLException {
        String sql = "INSERT INTO `danh_sach_san_pham` (`Mã sản phẩm`, `Tên sản phẩm`, `Đơn giá`) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sp.getMaSanPham());
            ps.setString(2, sp.getTenSanPham());
            ps.setBigDecimal(3, sp.getDonGia());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(SanPham sp) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return update(con, sp);
        }
    }

    public boolean update(Connection con, SanPham sp) throws SQLException {
        String sql = "UPDATE `danh_sach_san_pham` SET `Tên sản phẩm` = ?, `Đơn giá` = ? WHERE `Mã sản phẩm` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sp.getTenSanPham());
            ps.setBigDecimal(2, sp.getDonGia());
            ps.setString(3, sp.getMaSanPham());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String maSanPham) throws SQLException {
        String sql = "DELETE FROM `danh_sach_san_pham` WHERE `Mã sản phẩm` = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maSanPham);
            return ps.executeUpdate() > 0;
        }
    }

    private SanPham mapRow(ResultSet rs) throws SQLException {
        return new SanPham(
                rs.getString("Mã sản phẩm"),
                rs.getString("Tên sản phẩm"),
                rs.getBigDecimal("Đơn giá")
        );
    }
}