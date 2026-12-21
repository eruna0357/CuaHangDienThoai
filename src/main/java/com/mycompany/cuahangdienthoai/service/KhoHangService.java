
package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.dao.KhoHangDAO;
import com.mycompany.cuahangdienthoai.dao.SanPhamDAO;
import com.mycompany.cuahangdienthoai.model.KhoHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import java.sql.SQLException;
import java.util.List;

/**
 * Lớp nghiệp vụ xử lý Kho hàng.
 */
public class KhoHangService {

    private final KhoHangDAO khoHangDAO = new KhoHangDAO();
    private final SanPhamDAO sanPhamDAO = new SanPhamDAO();

    public List<KhoHang> layTatCa() throws SQLException {
        return khoHangDAO.findAll();
    }

    public List<KhoHang> timKiem(String tuKhoa) throws SQLException {
        return khoHangDAO.search(tuKhoa);
    }

    public void themKhoHang(KhoHang kho) throws SQLException {
        SanPham sp = sanPhamDAO.findById(kho.getMaSanPham())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Mã sản phẩm '" + kho.getMaSanPham() + "' chưa tồn tại trong Danh sách sản phẩm."));
        if (khoHangDAO.findById(kho.getMaSanPham()).isPresent()) {
            throw new IllegalArgumentException(
                    "Sản phẩm '" + kho.getMaSanPham() + "' đã có trong kho hàng. Hãy dùng chức năng Sửa.");
        }
        // Giữ tên sản phẩm đồng bộ nếu người dùng không nhập khác
        if (kho.getTenSanPham() == null || kho.getTenSanPham().isBlank()) {
            kho.setTenSanPham(sp.getTenSanPham());
        }
        khoHangDAO.insert(kho);
    }

    public void suaKhoHang(KhoHang kho) throws SQLException {
        boolean updated = khoHangDAO.update(kho);
        if (!updated) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm '" + kho.getMaSanPham() + "' trong kho hàng.");
        }
    }

    public void xoaKhoHang(String maSanPham) throws SQLException {
        boolean deleted = khoHangDAO.delete(maSanPham);
        if (!deleted) {
            throw new IllegalArgumentException("Không tìm thấy sản phẩm '" + maSanPham + "' trong kho để xóa.");
        }
    }
}
