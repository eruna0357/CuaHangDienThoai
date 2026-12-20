package com.mycompany.cuahangdienthoai.service;

import com.mycompany.cuahangdienthoai.dao.DonMuaDAO;
import com.mycompany.cuahangdienthoai.dao.KhachHangDAO;
import com.mycompany.cuahangdienthoai.dao.KhoHangDAO;
import com.mycompany.cuahangdienthoai.dao.SanPhamDAO;
import com.mycompany.cuahangdienthoai.model.DonMua;
import com.mycompany.cuahangdienthoai.model.KhoHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;//khai báo

/**
 * Lớp nghiệp vụ xử lý Đơn khách mua hàng kèm giao dịch cập nhật Kho hàng và Khách hàng.
 */
public class DonMuaService {

    private final DonMuaDAO donMuaDAO = new DonMuaDAO();
    private final SanPhamDAO sanPhamDAO = new SanPhamDAO();
    private final KhoHangDAO khoHangDAO = new KhoHangDAO(); //  lock dữ liệu lại để thao tác với đơn mua
    private final KhachHangDAO khachHangDAO = new KhachHangDAO();

    public List<DonMua> layTatCa() throws SQLException {//từ dtb lấy tất cả giá trị trong list đơn mưa
        return donMuaDAO.findAll();
    }

    public List<DonMua> timKiem(String tuKhoa) throws SQLException {// từ dtb  tìm kiếm  từ  khoá từ  list dơnmua
        return donMuaDAO.search(tuKhoa);
    }

    public BigDecimal tinhThanhTien(String maSanPham, int soLuong) throws SQLException {
        SanPham sp = sanPhamDAO.findById(maSanPham) // tim san pham tu ma sanpham
                .orElseThrow(() -> new IllegalArgumentException("Mã sản phẩm '" + maSanPham + "' không tồn tại."));// ko  tìm thấy thì báo lỗi
        return sp.getDonGia().multiply(BigDecimal.valueOf(soLuong));//  nhân đơn giá với số lg ra thành tiền
    }

    /**
     * Tạo đơn mua mới: kiểm tra tồn kho -> thêm đơn -> trừ tồn kho -> cập nhật mã đơn mới nhất cho khách.
     */
    public void taoDonMua(DonMua dm) throws SQLException { //  khơi tạo và kết nôi sql
        try (Connection con = DBConnection.getConnection()) {// kết nối dtb 
            con.setAutoCommit(false); // kiểm  soát thông tin bằng commit
            try {
                if (donMuaDAO.findById(con, dm.getMaDonMua()).isPresent()) {// kiểm  tra mã đơn mua tồn tại ch
                    throw new IllegalArgumentException("Mã đơn mua '" + dm.getMaDonMua() + "' đã tồn tại.");// tồn tại rồi thì  báo
                }
                sanPhamDAO.findById(con, dm.getMaSanPham())
                        .orElseThrow(() -> new IllegalArgumentException("Mã sản phẩm '" + dm.getMaSanPham() + "' không tồn tại."));
                                  // chưa tồn tại , tạo new và thong báo
                KhoHang kho = khoHangDAO.findById(con, dm.getMaSanPham())
                        .orElseThrow(() -> new IllegalArgumentException( 
                                "Sản phẩm '" + dm.getMaSanPham() + "' chưa có trong kho hàng."));// tìm sản phẩm trong kho , ch có thì báo
                if (kho.getSoLuong() < dm.getSoLuong()) { // số lg kho ít hơn số lg cần thì báo ko tồn tại 
                    throw new IllegalArgumentException(
                            "Số lượng tồn kho không đủ! Tồn hiện tại của '" + dm.getMaSanPham()
                            + "' chỉ còn " + kho.getSoLuong() + ".");// báo số lượng kho
                }

                donMuaDAO.insert(con, dm); // thêm đơn  hàng
                khoHangDAO.adjustStock(con, dm.getMaSanPham(), -dm.getSoLuong()); //trừ hàng trong kho

                if (dm.getMaKhachHang() != null && !dm.getMaKhachHang().isBlank()) { //cập nhật mã kh ,nếu  ch có
                    khachHangDAO.updateLatestOrder(con, dm.getMaKhachHang(), dm.getMaDonMua());// thì tạo
                }
                con.commit(); // xác nhận và lưu vào  dtb khi  thành  công
            } catch (SQLException | RuntimeException ex) {
                con.rollback(); // hoàn tác các thay đổi
                throw ex; // ném lỗi ra ngoài để xử lý 
            }
        }
    }

    /**
     * Cập nhật đơn mua: hoàn tồn kho của đơn cũ, kiểm tra và trừ tồn kho theo đơn mới.
     */
    public void suaDonMua(DonMua dmMoi) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                DonMua dmCu = donMuaDAO.findById(con, dmMoi.getMaDonMua()) // tìm dơn mua 
                        .orElseThrow(() -> new IllegalArgumentException( // ko có thì ném  ra ngoại lệ
                                "Không tìm thấy đơn mua có mã '" + dmMoi.getMaDonMua() + "'.")); // báo
                sanPhamDAO.findById(con, dmMoi.getMaSanPham()) //tìm mã sp 
                        .orElseThrow(() -> new IllegalArgumentException( //  ko  có ra nle
                                "Mã sản phẩm '" + dmMoi.getMaSanPham() + "' không tồn tại.")); //  báo

                // Hoàn trả tồn kho cũ trước khi kiểm tra tồn kho mới
                khoHangDAO.adjustStock(con, dmCu.getMaSanPham(), dmCu.getSoLuong()); // điều chỉnh slg tồnkho , ktra mã sp và slg cũ

                KhoHang khoMoi = khoHangDAO.findById(con, dmMoi.getMaSanPham()) //  ktra spham mới có trong kho k
                        .orElseThrow(() -> new IllegalArgumentException( // ko cso thì nle
                                "Sản phẩm '" + dmMoi.getMaSanPham() + "' chưa có trong kho hàng."));// báo
                if (khoMoi.getSoLuong() < dmMoi.getSoLuong()) { // solg  trong kho < cần mua mới
                    throw new IllegalArgumentException( //ra  ngle
                            "Số lượng tồn kho không đủ để cập nhật! Tồn khả dụng: " + khoMoi.getSoLuong() + "."); // không mua dc vì ko có hàng
                }

                khoHangDAO.adjustStock(con, dmMoi.getMaSanPham(), -dmMoi.getSoLuong()); // nếu tồn kho đủ thì trừ
                donMuaDAO.update(con, dmMoi);

                if (dmMoi.getMaKhachHang() != null && !dmMoi.getMaKhachHang().isBlank()) { // ktra mã kh
                    khachHangDAO.updateLatestOrder(con, dmMoi.getMaKhachHang(), dmMoi.getMaDonMua()); // update đơn mua
                }
                con.commit(); // cf  gd
            } catch (SQLException | RuntimeException ex) {  //ktra lỗi bị  ném ra
                con.rollback();// hoàn tác thay  đổi ch  dc
                throw ex;  //ném ra để xử lý
            }
        }
    }

    /**
     * Xóa đơn mua và hoàn trả số lượng sản phẩm vào kho hàng trong cùng giao dịch.
     */
    public void xoaDonMua(String maDonMua) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                DonMua dmCu = donMuaDAO.findById(con, maDonMua) //tìm mã đơn 
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Không tìm thấy đơn mua có mã '" + maDonMua + "' để xóa."));// ko có thì ko xoá dc
                donMuaDAO.delete(con, maDonMua);// xoá đơn mua
                khoHangDAO.adjustStock(con, dmCu.getMaSanPham(), dmCu.getSoLuong());
                con.commit(); // hoàn láiarn phẩm vào kho vì huỷ đơn
            } catch (SQLException | RuntimeException ex) { // bắt lỗi
                con.rollback(); // hoàn tác
                throw ex; //trả lại 
            }
        }
    }
}
