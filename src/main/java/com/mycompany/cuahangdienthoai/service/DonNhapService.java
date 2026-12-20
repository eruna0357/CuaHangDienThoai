package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.dao.DonNhapDAO;
import com.mycompany.cuahangdienthoai.dao.KhoHangDAO;
import com.mycompany.cuahangdienthoai.dao.SanPhamDAO;
import com.mycompany.cuahangdienthoai.model.DonNhap;
import com.mycompany.cuahangdienthoai.model.KhoHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Lớp nghiệp vụ xử lý Đơn nhập hàng kèm giao dịch cập nhật Kho hàng.
 */
public class DonNhapService {

    private final DonNhapDAO donNhapDAO = new DonNhapDAO();
    private final SanPhamDAO sanPhamDAO = new SanPhamDAO();
    private final KhoHangDAO khoHangDAO = new KhoHangDAO();

    public List<DonNhap> layTatCa() throws SQLException {
        return donNhapDAO.findAll();
    }

    public List<DonNhap> timKiem(String tuKhoa) throws SQLException {
        return donNhapDAO.search(tuKhoa);
    }

    /**
     * Thêm đơn nhập hàng và cộng số lượng vào bảng {@code kho_hang} trong cùng giao dịch.
     */
    public void taoDonNhap(DonNhap dn) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                if (donNhapDAO.findById(con, dn.getMaDonNhap()).isPresent()) {
                    throw new IllegalArgumentException("Mã đơn nhập '" + dn.getMaDonNhap() + "' đã tồn tại.");
                }
                SanPham sp = sanPhamDAO.findById(con, dn.getMaSanPham())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Mã sản phẩm '" + dn.getMaSanPham() + "' không tồn tại."));

                donNhapDAO.insert(con, dn);
                if (khoHangDAO.findById(con, sp.getMaSanPham()).isPresent()) {
                    khoHangDAO.adjustStock(con, sp.getMaSanPham(), dn.getSoLuong());
                } else {
                    khoHangDAO.insert(con, new KhoHang(sp.getMaSanPham(), sp.getTenSanPham(), dn.getSoLuong()));
                }
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            }
        }
    }

    /**
     * Sửa đơn nhập hàng và điều chỉnh tồn kho tương ứng (trừ số lượng cũ, cộng số lượng mới).
     */
    public void suaDonNhap(DonNhap dnMoi) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                DonNhap dnCu = donNhapDAO.findById(con, dnMoi.getMaDonNhap())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Không tìm thấy đơn nhập có mã '" + dnMoi.getMaDonNhap() + "'."));
                SanPham spMoi = sanPhamDAO.findById(con, dnMoi.getMaSanPham())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Mã sản phẩm '" + dnMoi.getMaSanPham() + "' không tồn tại."));

                KhoHang khoCu = khoHangDAO.findById(con, dnCu.getMaSanPham())
                        .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tồn kho của sản phẩm cũ."));
                if (khoCu.getSoLuong() < dnCu.getSoLuong()) {
                    throw new IllegalArgumentException(
                            "Không thể sửa đơn nhập vì số lượng tồn kho hiện tại (" + khoCu.getSoLuong()
                            + ") nhỏ hơn số lượng đã nhập của đơn cũ (" + dnCu.getSoLuong() + ").");
                }

                khoHangDAO.adjustStock(con, dnCu.getMaSanPham(), -dnCu.getSoLuong());
                if (khoHangDAO.findById(con, spMoi.getMaSanPham()).isPresent()) {
                    khoHangDAO.adjustStock(con, spMoi.getMaSanPham(), dnMoi.getSoLuong());
                } else {
                    khoHangDAO.insert(con, new KhoHang(spMoi.getMaSanPham(), spMoi.getTenSanPham(), dnMoi.getSoLuong()));
                }
                donNhapDAO.update(con, dnMoi);
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            }
        }
    }

    /**
     * Xóa đơn nhập hàng và trừ lại số lượng tương ứng trong kho (nếu đủ tồn).
     */
    public void xoaDonNhap(String maDonNhap) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                DonNhap dnCu = donNhapDAO.findById(con, maDonNhap)
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Không tìm thấy đơn nhập có mã '" + maDonNhap + "' để xóa."));

                KhoHang kho = khoHangDAO.findById(con, dnCu.getMaSanPham())
                        .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tồn kho sản phẩm."));
                if (kho.getSoLuong() < dnCu.getSoLuong()) {
                    throw new IllegalArgumentException(
                            "Không thể xóa đơn nhập vì tồn kho hiện tại (" + kho.getSoLuong()
                            + ") nhỏ hơn số lượng đã nhập (" + dnCu.getSoLuong() + ").");
                }

                donNhapDAO.delete(con, maDonNhap);
                khoHangDAO.adjustStock(con, dnCu.getMaSanPham(), -dnCu.getSoLuong());
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            }
        }
    }
}
