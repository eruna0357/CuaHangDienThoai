package com.mycompany.cuahangdienthoai.dao;

import com.mycompany.cuahangdienthoai.model.KhachHang;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO thao tác bảng {@code danh_sach_khach_hang}.
 */
public class KhachHangDAO implements GenericDAO<KhachHang, String> {

    private static final String SELECT_COLS =
            "`Mã khách hàng`, `Tên khách hàng`, `Số điện thoại`, `Địa chỉ`, `Mã đơn mua`";

    @Override
    public List<KhachHang> findAll() throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_khach_hang` ORDER BY `Mã khách hàng`";
        List<KhachHang> list = new ArrayList<>();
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
    public Optional<KhachHang> findById(String maKhachHang) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_khach_hang` WHERE `Mã khách hàng` = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maKhachHang);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<KhachHang> search(String keyword) throws SQLException {
        String sql = "SELECT " + SELECT_COLS + " FROM `danh_sach_khach_hang` "
                + "WHERE `Mã khách hàng` LIKE ? OR `Tên khách hàng` LIKE ? "
                + "OR `Số điện thoại` LIKE ? OR `Mã đơn mua` LIKE ? "
                + "ORDER BY `Mã khách hàng`";
        List<KhachHang> list = new ArrayList<>();
        String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ps.setString(4, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    @Override
    public boolean insert(KhachHang kh) throws SQLException {
        String sql = "INSERT INTO `danh_sach_khach_hang` "
                + "(`Mã khách hàng`, `Tên khách hàng`, `Số điện thoại`, `Địa chỉ`, `Mã đơn mua`) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kh.getMaKhachHang());
            ps.setString(2, kh.getTenKhachHang());
            ps.setString(3, kh.getSoDienThoai());
            ps.setString(4, kh.getDiaChi());
            if (kh.getMaDonMua() == null || kh.getMaDonMua().isBlank()) {
                ps.setNull(5, Types.VARCHAR);
            } else {
                ps.setString(5, kh.getMaDonMua().trim());
            }
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(KhachHang kh) throws SQLException {
        String sql = "UPDATE `danh_sach_khach_hang` "
                + "SET `Tên khách hàng` = ?, `Số điện thoại` = ?, `Địa chỉ` = ?, `Mã đơn mua` = ? "
                + "WHERE `Mã khách hàng` = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kh.getTenKhachHang());
            ps.setString(2, kh.getSoDienThoai());
            ps.setString(3, kh.getDiaChi());
            if (kh.getMaDonMua() == null || kh.getMaDonMua().isBlank()) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, kh.getMaDonMua().trim());
            }
            ps.setString(5, kh.getMaKhachHang());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateLatestOrder(Connection con, String maKhachHang, String maDonMua) throws SQLException {
        String sql = "UPDATE `danh_sach_khach_hang` SET `Mã đơn mua` = ? WHERE `Mã khách hàng` = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            if (maDonMua == null || maDonMua.isBlank()) {
                ps.setNull(1, Types.VARCHAR);
            } else {
                ps.setString(1, maDonMua.trim());
            }
            ps.setString(2, maKhachHang);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String maKhachHang) throws SQLException {
        String sql = "DELETE FROM `danh_sach_khach_hang` WHERE `Mã khách hàng` = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maKhachHang);
            return ps.executeUpdate() > 0;
        }
    }

    private KhachHang mapRow(ResultSet rs) throws SQLException {
        return new KhachHang(
                rs.getString("Mã khách hàng"),
                rs.getString("Tên khách hàng"),
                rs.getString("Số điện thoại"),
                rs.getString("Địa chỉ"),
                rs.getString("Mã đơn mua")
        );
    }
}
