package com.mycompany.cuahangdienthoai.dao;

import com.mycompany.quanlycuahangdienthoai.model.KhoHang;
import com.mycompany.quanlycuahangdienthoai.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO thao tác bảng {@code kho_hang}.
 */
public class KhoHangDAO implements GenericDAO<KhoHang, String> {

    private static final String SELECT_COLS = "`Mã sản phẩm`, `Tên sản phẩm`, `Số lượng`";

    @Override
    public List<KhoHang> findAll() throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `kho_hang` ORDER BY `Mã sản phẩm`";
        List<KhoHang> list = new ArrayList<>();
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
    public Optional<KhoHang> findById(String maSanPham) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return findById(con, maSanPham);
        }
    }

    public Optional<KhoHang> findById(Connection con, String maSanPham) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `kho_hang` WHERE `Mã sản phẩm` = ?";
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
    public List<KhoHang> search(String keyword) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `kho_hang` "
                + "WHERE `Mã sản phẩm` LIKE ? OR `Tên sản phẩm` LIKE ? ORDER BY `Mã sản phẩm`";
        List<KhoHang> list = new ArrayList<>();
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
    public boolean insert(KhoHang kho) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return insert(con, kho);
        }
    }

    public boolean insert(Connection con, KhoHang kho) throws SQLException {
        String sql = "INSERT INTO `kho_hang` (`Mã sản phẩm`, `Tên sản phẩm`, `Số lượng`) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kho.getMaSanPham());
            ps.setString(2, kho.getTenSanPham());
            ps.setInt(3, kho.getSoLuong());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(KhoHang kho) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            return update(con, kho);
        }
    }

    public boolean update(Connection con, KhoHang kho) throws SQLException {
        String sql = "UPDATE `kho_hang` SET `Tên sản phẩm` = ?, `Số lượng` = ? WHERE `Mã sản phẩm` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kho.getTenSanPham());
            ps.setInt(2, kho.getSoLuong());
            ps.setString(3, kho.getMaSanPham());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean syncProductName(Connection con, String maSanPham, String tenSanPham) throws SQLException {
        String sql = "UPDATE `kho_hang` SET `Tên sản phẩm` = ? WHERE `Mã sản phẩm` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tenSanPham);
            ps.setString(2, maSanPham);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean adjustStock(Connection con, String maSanPham, int delta) throws SQLException {
        String sql = "UPDATE `kho_hang` SET `Số lượng` = `Số lượng` + ? WHERE `Mã sản phẩm` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, delta);
            ps.setString(2, maSanPham);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String maSanPham) throws SQLException {
        String sql = "DELETE FROM `kho_hang` WHERE `Mã sản phẩm` = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maSanPham);
            return ps.executeUpdate() > 0;
        }
    }

    private KhoHang mapRow(ResultSet rs) throws SQLException {
        return new KhoHang(
                rs.getString("Mã sản phẩm"),
                rs.getString("Tên sản phẩm"),
                rs.getInt("Số lượng")
        );
    }
}
