package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.dao.KhoHangDAO;
import com.mycompany.cuahangdienthoai.dao.SanPhamDAO;
import com.mycompany.cuahangdienthoai.model.KhoHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Lớp nghiệp vụ xử lý Sản phẩm đồng bộ với Kho hàng trong cùng giao dịch (transaction).
 */
public class SanPhamService {

    private final SanPhamDAO sanPhamDAO = new SanPhamDAO();
    private final KhoHangDAO khoHangDAO = new KhoHangDAO();

    public List<SanPham> layTatCa() throws SQLException {
        return sanPhamDAO.findAll();
    }

    public List<SanPham> timKiem(String tuKhoa) throws SQLException {
        return sanPhamDAO.search(tuKhoa);
    }

    /**
     * Thêm sản phẩm mới và tự động tạo bản ghi tồn kho ban đầu (= 0) trong một giao dịch.
     */
    public void themSanPham(SanPham sp, int soLuongBanDau) throws SQLException {
        if (sanPhamDAO.findById(sp.getMaSanPham()).isPresent()) {
            throw new IllegalArgumentException("Mã sản phẩm '" + sp.getMaSanPham() + "' đã tồn tại.");
        }
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                sanPhamDAO.insert(con, sp);
                if (khoHangDAO.findById(con, sp.getMaSanPham()).isEmpty()) {
                    khoHangDAO.insert(con, new KhoHang(sp.getMaSanPham(), sp.getTenSanPham(), soLuongBanDau));
                }
                con.commit();
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            }
        }
    }

    /**
     * Cập nhật sản phẩm và đồng bộ tên sản phẩm sang bảng {@code kho_hang}.
     */
    public void suaSanPham(SanPham sp) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                boolean updated = sanPhamDAO.update(con, sp);
                if (!updated) {
                    throw new IllegalArgumentException("Không tìm thấy sản phẩm có mã '" + sp.getMaSanPham() + "'.");
                }
                khoHangDAO.syncProductName(con, sp.getMaSanPham(), sp.getTenSanPham());
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            }
        }
    }

    public void xoaSanPham(String maSanPham) throws SQLException {
        boolean deleted = sanPhamDAO.delete(maSanPham);
        if (!deleted) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm có mã '" + maSanPham + "' để xóa.");
        }
    }
}
