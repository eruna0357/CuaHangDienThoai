
package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.model.DonMua;
import com.mycompany.cuahangdienthoai.model.KhachHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.service.DonMuaService;
import com.mycompany.cuahangdienthoai.service.KhachHangService;
import com.mycompany.cuahangdienthoai.service.SanPhamService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Hoadon extends JFrame {

    private JTextArea txtHoaDon;

    private final DonMuaService donMuaService = new DonMuaService();
    private final KhachHangService khachHangService = new KhachHangService();
    private final SanPhamService sanPhamService = new SanPhamService();

    private final Color mauChu = new Color(40, 55, 75);
    private final Color mauChuDao = new Color(35, 95, 150);
    private final Color mauNen = new Color(245, 247, 250);

    public Hoadon(String maDon) {
        setTitle("Hóa đơn bán hàng");
        setSize(600, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(mauNen);

        // Phần tiêu đề
        JPanel pnlHeader = new JPanel();
        pnlHeader.setLayout(new BoxLayout(pnlHeader, BoxLayout.Y_AXIS));
        pnlHeader.setBackground(Color.WHITE);
        pnlHeader.setBorder(new EmptyBorder(20, 10, 15, 10));

        JLabel lblCuaHang = new JLabel("CỬA HÀNG ĐIỆN THOẠI");
        lblCuaHang.setFont(new Font("Arial", Font.BOLD, 25));
        lblCuaHang.setForeground(mauChuDao);
        lblCuaHang.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblDiaChi = new JLabel("Địa chỉ: Hà Nội");
        lblDiaChi.setFont(new Font("Arial", Font.PLAIN, 13));
        lblDiaChi.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblHotline = new JLabel("Hotline: 09xxxxxxxx");
        lblHotline.setFont(new Font("Arial", Font.PLAIN, 13));
        lblHotline.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTieuDe = new JLabel("HÓA ĐƠN BÁN HÀNG");
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 21));
        lblTieuDe.setForeground(mauChu);
        lblTieuDe.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnlHeader.add(lblCuaHang);
        pnlHeader.add(Box.createVerticalStrut(8));
        pnlHeader.add(lblDiaChi);
        pnlHeader.add(lblHotline);
        pnlHeader.add(Box.createVerticalStrut(20));
        pnlHeader.add(lblTieuDe);

        // Nội dung hóa đơn
        txtHoaDon = new JTextArea();
        txtHoaDon.setEditable(false);
        txtHoaDon.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtHoaDon.setForeground(mauChu);
        txtHoaDon.setBackground(Color.WHITE);
        txtHoaDon.setMargin(new Insets(20, 20, 20, 20));
        txtHoaDon.setLineWrap(true);
        txtHoaDon.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtHoaDon);
        scroll.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        scroll.getViewport().setBackground(Color.WHITE);

        // Các nút chức năng
        JPanel pnlButton = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        pnlButton.setBackground(Color.WHITE);

        JButton btnIn = new JButton("In hóa đơn");
        JButton btnDong = new JButton("Đóng");

        btnIn.setFont(new Font("Arial", Font.BOLD, 14));
        btnIn.setBackground(mauChuDao);
        btnIn.setForeground(Color.WHITE);
        btnIn.setFocusPainted(false);
        btnIn.setPreferredSize(new Dimension(130, 38));

        btnDong.setFont(new Font("Arial", Font.BOLD, 14));
        btnDong.setBackground(new Color(220, 225, 230));
        btnDong.setForeground(mauChu);
        btnDong.setFocusPainted(false);
        btnDong.setPreferredSize(new Dimension(110, 38));

        btnIn.addActionListener(e -> {
            try {
                txtHoaDon.print();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Không thể in hóa đơn: " + ex.getMessage());
            }
        });

        btnDong.addActionListener(e -> dispose());

        pnlButton.add(btnIn);
        pnlButton.add(btnDong);

        add(pnlHeader, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(pnlButton, BorderLayout.SOUTH);

        hienThiHoaDon(maDon);
    }

    private void hienThiHoaDon(String maDon) {
        try {
            DonMua dm = donMuaService.layTatCa().stream()
                    .filter(d -> d.getMaDonMua().equals(maDon))
                    .findFirst()
                    .orElseThrow(() -> new Exception("Không tìm thấy đơn mua!"));

            String tenKhach = "Khách lẻ";

            if (dm.getMaKhachHang() != null) {
                for (KhachHang kh : khachHangService.layTatCa()) {
                    if (kh.toString().startsWith(dm.getMaKhachHang())) {
                        tenKhach = kh.toString();
                        break;
                    }
                }
            }

            String tenSanPham = dm.getMaSanPham();

            for (SanPham sp : sanPhamService.layTatCa()) {
                if (sp.toString().startsWith(dm.getMaSanPham())) {
                    tenSanPham = sp.toString();
                    break;
                }
            }

            BigDecimal donGia = dm.getThanhTien()
                    .divide(BigDecimal.valueOf(dm.getSoLuong()), 2,
                            java.math.RoundingMode.HALF_UP);

            NumberFormat nf = NumberFormat.getInstance(
                    new Locale("vi", "VN"));

            String noiDung =
                    "Mã hóa đơn: " + dm.getMaDonMua() + "\n"
                    + "Ngày mua: " + dm.getNgayMuaHang() + "\n"
                    + "----------------------------------------------\n"
                    + "THÔNG TIN KHÁCH HÀNG\n"
                    + "Khách hàng: " + tenKhach + "\n"
                    + "----------------------------------------------\n"
                    + "CHI TIẾT ĐƠN HÀNG\n"
                    + "Sản phẩm: " + tenSanPham + "\n"
                    + "Số lượng: " + dm.getSoLuong() + "\n"
                    + "Đơn giá: " + nf.format(donGia) + " đ\n"
                    + "Thành tiền: " + nf.format(dm.getThanhTien()) + " đ\n"
                    + "----------------------------------------------\n"
                    + "TỔNG THANH TOÁN: "
                    + nf.format(dm.getThanhTien()) + " đ\n"
                    + "----------------------------------------------\n\n"
                    + "             CẢM ƠN QUÝ KHÁCH!\n"
                    + "       Hẹn gặp lại quý khách lần sau.";

            txtHoaDon.setText(noiDung);
            txtHoaDon.setCaretPosition(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi hiển thị hóa đơn: " + ex.getMessage());
        }
    }
}
