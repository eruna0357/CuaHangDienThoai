package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.dao.KhachHangDAO;
import com.mycompany.cuahangdienthoai.model.KhachHang;
import java.sql.SQLException;
import java.util.List;

/**
 * Lớp nghiệp vụ xử lý Khách hàng.
 */
public class KhachHangService {

    private final KhachHangDAO khachHangDAO = new KhachHangDAO();

    public List<KhachHang> layTatCa() throws SQLException {
        return khachHangDAO.findAll();
    }

    public List<KhachHang> timKiem(String tuKhoa) throws SQLException {
        return khachHangDAO.search(tuKhoa);
    }

    public void themKhachHang(KhachHang kh) throws SQLException {
        if (khachHangDAO.findById(kh.getMaKhachHang()).isPresent()) {
            throw new IllegalArgumentException("Mã khách hàng '" + kh.getMaKhachHang() + "' đã tồn tại.");
        }
        khachHangDAO.insert(kh);
    }

    public void suaKhachHang(KhachHang kh) throws SQLException {
        boolean updated = khachHangDAO.update(kh);
        if (!updated) {
            throw new IllegalArgumentException("Không tìm thấy khách hàng có mã '" + kh.getMaKhachHang() + "'.");
        }
    }

    public void xoaKhachHang(String maKhachHang) throws SQLException {
        boolean deleted = khachHangDAO.delete(maKhachHang);
        if (!deleted) {
            throw new IllegalArgumentException("Không tìm thấy khách hàng có mã '" + maKhachHang + "' để xóa.");
        }
    }
}
