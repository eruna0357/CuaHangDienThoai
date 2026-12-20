package com.mycompany.cuahangdienthoai.dao;

import com.mycompany.cuahangdienthoai.model.DonMua;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional; // khai bao thu vien

/**
 * DAO thao tác bảng {@code don_khach_mua_hang}.
 */
public class DonMuaDAO implements GenericDAO<DonMua, String> {
//khai bao , tạo 1  interface  , giông như lớp , kieu  string
    private static final String SELECT_COLS = // biến cố định thuộc về lớp , lưu  cột
            "`Mã đơn mua`, `Mã khách hàng`, `Mã sản phẩm`, `Số lượng`, `Thành tiền`, `Ngày mua hàng`";

    @Override
    public List<DonMua> findAll() throws SQLException { // truy van du lieu từ DONMUADAO trả về danh sách đơn mua
        String sql = "SELECT " + SELECT_COLS + " FROM `don_khach_mua_hang` ORDER BY `Ngày mua hàng` DESC, `Mã đơn mua`";
        List<DonMua> list = new ArrayList<>();// tạo list DONMUA
        try (Connection con = DBConnection.getConnection();//kết nôi csdl
             PreparedStatement ps = con.prepareStatement(sql);// cb lệnh sql
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {//vòng lặp để truy vấn duyệt  qua từng dfong dl trả về
                list.add(mapRow(rs));//thêm dữ liệu  vào list
            }
        }
        return list;
    }

    @Override
    public Optional<DonMua> findById(String maDonMua) throws SQLException {// tìm mã đơn mua trả về list
        try (Connection con = DBConnection.getConnection()) {//tạo kết nôi cssdl và database
            return findById(con, maDonMua);// tìm theo phương thức khác
        }
    }

    public Optional<DonMua> findById(Connection con, String maDonMua) throws SQLException {//ket nối csdl trả về  sql
        String sql = "SELECT " + SELECT_COLS + " FROM `don_khach_mua_hang` WHERE `Mã đơn mua` = ?";//tao  câu lệnh tìm đơn mua theo mã
        try (PreparedStatement ps = con.prepareStatement(sql)) { // cb câu lệnh sql
            ps.setString(1, maDonMua);//gán mã đơn mua cần tìm
            try (ResultSet rs = ps.executeQuery()) {// th truy  vấn và nhận  kq
                if (rs.next()) {//ktra có tìm thí ko
                    return Optional.of(mapRow(rs));// chuyển dữ liệu thành đơn mua trả về dòng kq
                }
            }
        }
                    return Optional.empty();//  trả rỗng
    }

    @Override
    public List<DonMua> search(String keyword) throws SQLException {// vẫn kết  nối  csdl vs dtb
        String sql = "SELECT " + SELECT_COLS + " FROM `don_khach_mua_hang` "
                + "WHERE `Mã đơn mua` LIKE ? OR IFNULL(`Mã khách hàng`, '') LIKE ? OR `Mã sản phẩm` LIKE ? "
                + "ORDER BY `Ngày mua hàng` DESC, `Mã đơn mua`";//tìm kiếm theo từ khoá
        List<DonMua> list = new ArrayList<>();// tạo  list mới
        String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";//ktra lỗi  từ khoá
        try (Connection con = DBConnection.getConnection();//tạo lệnh csdl và kết  nối dtb
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);//truyền từ khoá
            ps.setString(3, pattern);
            try (ResultSet rs = ps.executeQuery()) {// thực hiện
                while (rs.next()) {// vòng lăp tìm kiếm ra  kết quả  thì thôi
                    list.add(mapRow(rs));//trả kq
                }
            }
        }
        return list;
    }

    @Override// ghi đè phương thức
    public boolean insert(DonMua dm) throws SQLException {//thêm đơn mua sql
        try (Connection con = DBConnection.getConnection()) {//kn sql dtb
            return insert(con, dm);// gọi phương thức th thêm dl
        }
    }

    public boolean insert(Connection con, DonMua dm) throws SQLException {//kết nối  dtb và thêm đối tượng đơn mua cần thêm
        String sql = "INSERT INTO `don_khach_mua_hang` "
                + "(`Mã đơn mua`, `Mã khách hàng`, `Mã sản phẩm`, `Số lượng`, `Thành tiền`, `Ngày mua hàng`) "
                + "VALUES (?, ?, ?, ?, ?, ?)"; // câu lệnh sql để thêm
        try (PreparedStatement ps = con.prepareStatement(sql)) {//cbi câu lệnh sql
            ps.setString(1, dm.getMaDonMua());//gán đơn mua
            if (dm.getMaKhachHang() == null || dm.getMaKhachHang().isBlank()) {//ktra mã khang , không có thì để NULL , có thì thêm vào
                ps.setNull(2, Types.VARCHAR);
            } else {
                ps.setString(2, dm.getMaKhachHang().trim());
            }
            ps.setString(3, dm.getMaSanPham());
            ps.setInt(4, dm.getSoLuong());
            ps.setBigDecimal(5, dm.getThanhTien());
            ps.setDate(6, Date.valueOf(dm.getNgayMuaHang()));// truyền dữ liệu vào câu lệnh sql
            return ps.executeUpdate() > 0;//thêm dl
        }
    }

    @Override//ghi đè interface
    public boolean update(DonMua dm) throws SQLException {//knoi cdsl và cập nhật đơn mua
        try (Connection con = DBConnection.getConnection()) {//tạo knoi dtbs csdl
            return update(con, dm);//gọi phương thức
        }
    }

    public boolean update(Connection con, DonMua dm) throws SQLException {//nhận knoi và ttin đơn mua cần nhập
        String sql = "UPDATE `don_khach_mua_hang` "
                + "SET `Mã khách hàng` = ?, `Mã sản phẩm` = ?, `Số lượng` = ?, `Thành tiền` = ?, `Ngày mua hàng` = ? "
                + "WHERE `Mã đơn mua` = ?";// câu lệnh sql
        try (PreparedStatement ps = con.prepareStatement(sql)) {// cb câu lệnh sql
            if (dm.getMaKhachHang() == null || dm.getMaKhachHang().isBlank()) {//ktra dữ liệu
                ps.setNull(1, Types.VARCHAR);
            } else {
                ps.setString(1, dm.getMaKhachHang().trim());
            }
            ps.setString(2, dm.getMaSanPham());
            ps.setInt(3, dm.getSoLuong());
            ps.setBigDecimal(4, dm.getThanhTien());
            ps.setDate(5, Date.valueOf(dm.getNgayMuaHang()));
            ps.setString(6, dm.getMaDonMua());// truyền  dlieu vào câu  lệnh dtb
            return ps.executeUpdate() > 0;//trả kqua
        }
    }

    @Override//ghi đè interface
    public boolean delete(String maDonMua) throws SQLException {//kết nối csdl và xoá đơn mua
        try (Connection con = DBConnection.getConnection()) {// kết nối dtb csdl
            return delete(con, maDonMua);//gọi phương thức
        }
    }

    public boolean delete(Connection con, String maDonMua) throws SQLException {// nhận kết nôi dtb  và mã đơn  cần xoa
        String sql = "DELETE FROM `don_khach_mua_hang` WHERE `Mã đơn mua` = ?"; // câu lệnh sql
        try (PreparedStatement ps = con.prepareStatement(sql)) {// cbi câu lệnh
            ps.setString(1, maDonMua);// truyền mã đơn mua
            return ps.executeUpdate() > 0;// thực hiện xoá nếu  lớn hơn 0
        }
    }

    /**
     * Truy vấn thống kê tổng số đơn và tổng doanh thu bán hàng (N3).
     */
    public BigDecimal getTongDoanhThu() throws SQLException { // kết nối dtb và lưu  tổng số tiền bigdemac
        String sql = "SELECT COALESCE(SUM(`Thành tiền`), 0) FROM `don_khach_mua_hang`";//  câu  lệnh sql
        try (Connection con = DBConnection.getConnection();// kết nối dtb  sql
             PreparedStatement ps = con.prepareStatement(sql);// cbi câu lệnh
             ResultSet rs = ps.executeQuery()) {// nhận kqua truy vấn
            return rs.next() ? rs.getBigDecimal(1) : BigDecimal.ZERO;// trả về kqua , ktra và trả về o  nếu o có kq
        }
    }

    private DonMua mapRow(ResultSet rs) throws SQLException { // chỉ dùng trong lớp này
        Date sqlDate = rs.getDate("Ngày mua hàng");// lấy ngày mua hàng dtb để dùng
        return new DonMua(//  tạo đơn mua  mới
                rs.getString("Mã đơn mua"),
                rs.getString("Mã khách hàng"),
                rs.getString("Mã sản phẩm"),
                rs.getInt("Số lượng"),
                rs.getBigDecimal("Thành tiền"),// truyền dữ liệu
                sqlDate == null ? null : sqlDate.toLocalDate() // nếu ngày null thì trả về null , đúng thì chuyển sang kiểu localdate
        );
    }
}
