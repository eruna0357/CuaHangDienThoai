package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.model.DonNhap;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.service.DonNhapService;
import com.mycompany.cuahangdienthoai.service.SanPhamService;
import com.mycompany.cuahangdienthoai.util.Validator;
import com.mycompany.cuahangdienthoai.view.UIHelper;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.PrinterException;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * JFrame Form xem trước và in hóa đơn đơn nhập hàng.
 */
public class InHoaDonNhapFrame extends javax.swing.JFrame {

    private static final DateTimeFormatter PRINT_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final DonNhapService donNhapService = new DonNhapService();
    private final SanPhamService sanPhamService = new SanPhamService();
    private final JFrame parentFrame;

    private List<DonNhap> danhSachDonNhap = new ArrayList<>();
    private final Map<String, SanPham> sanPhamMap = new HashMap<>();
    private boolean isUpdatingCombo = false;

    public InHoaDonNhapFrame() {
        this(null, null);
    }

    public InHoaDonNhapFrame(String maDonNhap) {
        this(null, maDonNhap);
    }

    public InHoaDonNhapFrame(JFrame parentFrame, String maDonNhap) {
        this.parentFrame = parentFrame;
        initComponents();
        setLocationRelativeTo(parentFrame);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                restoreParentFrame();
            }
        });

        refreshData(maDonNhap);
    }

    public final void refreshData(String preferredMaDon) {
        isUpdatingCombo = true;
        try {
            sanPhamMap.clear();
            for (SanPham sp : sanPhamService.layTatCa()) {
                sanPhamMap.put(sp.getMaSanPham(), sp);
            }

            danhSachDonNhap = donNhapService.layTatCa();
            cboDonNhap.removeAllItems();

            int selectedIndex = 0;
            for (int i = 0; i < danhSachDonNhap.size(); i++) {
                DonNhap dn = danhSachDonNhap.get(i);
                SanPham sp = sanPhamMap.get(dn.getMaSanPham());
                String tenSp = sp != null ? sp.getTenSanPham() : dn.getMaSanPham();
                cboDonNhap.addItem(dn.getMaDonNhap() + " - " + tenSp + " (SL: " + dn.getSoLuong() + ")");
                if (preferredMaDon != null && dn.getMaDonNhap().equalsIgnoreCase(preferredMaDon.trim())) {
                    selectedIndex = i;
                }
            }

            if (!danhSachDonNhap.isEmpty()) {
                cboDonNhap.setSelectedIndex(selectedIndex);
            }
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tải thông tin hóa đơn nhập hàng");
        } finally {
            isUpdatingCombo = false;
        }
        renderSelectedInvoice();
    }

    private DonNhap getSelectedDonNhap() {
        int idx = cboDonNhap.getSelectedIndex();
        if (idx < 0 || idx >= danhSachDonNhap.size()) {
            return null;
        }
        return danhSachDonNhap.get(idx);
    }

    private void renderSelectedInvoice() {
        DonNhap dn = getSelectedDonNhap();
        if (dn == null) {
            txtHoaDon.setText("Chưa có đơn nhập hàng nào để hiển thị hóa đơn.");
            btnInHoaDon.setEnabled(false);
            btnLuuTep.setEnabled(false);
            return;
        }

        btnInHoaDon.setEnabled(true);
        btnLuuTep.setEnabled(true);
        SanPham sp = sanPhamMap.get(dn.getMaSanPham());
        txtHoaDon.setText(buildInvoiceText(dn, sp));
        txtHoaDon.setCaretPosition(0);
    }

    private String buildInvoiceText(DonNhap dn, SanPham sp) {
        String tenSp = sp != null ? sp.getTenSanPham() : "(Không rõ tên sản phẩm)";
        String donGiaBan = sp != null ? Validator.formatMoney(sp.getDonGia()) : "Không có";
        BigDecimal thanhTien = dn.getThanhTien() != null ? dn.getThanhTien() : BigDecimal.ZERO;
        BigDecimal donGiaNhap = dn.getSoLuong() > 0
                ? thanhTien.divide(BigDecimal.valueOf(dn.getSoLuong()), 0, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
        String ngayNhap = dn.getNgayNhapHang() != null
                ? dn.getNgayNhapHang().format(Validator.DATE_FORMATTER)
                : "";

        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("                    CỬA HÀNG ĐIỆN THOẠI                     \n");
        sb.append("                HÓA ĐƠN NHẬP HÀNG (PHIẾU NHẬP)            \n");
        sb.append("============================================================\n");
        sb.append(String.format("%-18s: %s%n", "Mã đơn nhập", dn.getMaDonNhap()));
        sb.append(String.format("%-18s: %s%n", "Ngày nhập hàng", ngayNhap));
        sb.append("------------------------------------------------------------\n");
        sb.append("CHI TIẾT SẢN PHẨM NHẬP\n");
        sb.append("------------------------------------------------------------\n");
        sb.append(String.format("%-18s: %s%n", "Mã sản phẩm", dn.getMaSanPham()));
        sb.append(String.format("%-18s: %s%n", "Tên sản phẩm", tenSp));
        sb.append(String.format("%-18s: %s%n", "Đơn giá bán", donGiaBan));
        sb.append(String.format("%-18s: %d%n", "Số lượng nhập", dn.getSoLuong()));
        sb.append(String.format("%-18s: %s%n", "Đơn giá nhập", Validator.formatMoney(donGiaNhap)));
        sb.append("------------------------------------------------------------\n");
        sb.append(String.format("%-18s: %s%n", "TỔNG THÀNH TIỀN", Validator.formatMoney(thanhTien)));
        sb.append("============================================================\n");
        sb.append(String.format("%-18s: %s%n", "Ngày in hóa đơn", LocalDateTime.now().format(PRINT_TIME_FORMATTER)));
        sb.append("\n");
        sb.append("     Người lập phiếu               Thủ kho / Nhà cung cấp   \n");
        sb.append("   (Ký, ghi rõ họ tên)              (Ký, ghi rõ họ tên)     \n");
        return sb.toString();
    }

    private void restoreParentFrame() {
        if (parentFrame != null && parentFrame.isDisplayable()) {
            parentFrame.setVisible(true);
            parentFrame.toFront();
            parentFrame.requestFocus();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboDonNhap = new javax.swing.JComboBox<>();
        btnLamMoi = new javax.swing.JButton();
        pnlPreview = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtHoaDon = new javax.swing.JTextArea();
        btnInHoaDon = new javax.swing.JButton();
        btnLuuTep = new javax.swing.JButton();
        btnQuayLai = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("In hóa đơn nhập hàng");

        pnlTop.setBorder(javax.swing.BorderFactory.createTitledBorder("Chọn đơn nhập hàng"));

        jLabel1.setText("Đơn nhập:");

        cboDonNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboDonNhapActionPerformed(evt);
            }
        });

        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cboDonNhap, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLamMoi)
                .addContainerGap())
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboDonNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlPreview.setBorder(javax.swing.BorderFactory.createTitledBorder("Xem trước hóa đơn"));

        txtHoaDon.setEditable(false);
        txtHoaDon.setColumns(60);
        txtHoaDon.setFont(new java.awt.Font("Monospaced", 0, 13)); // NOI18N
        txtHoaDon.setRows(20);
        jScrollPane1.setViewportView(txtHoaDon);

        javax.swing.GroupLayout pnlPreviewLayout = new javax.swing.GroupLayout(pnlPreview);
        pnlPreview.setLayout(pnlPreviewLayout);
        pnlPreviewLayout.setHorizontalGroup(
            pnlPreviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPreviewLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlPreviewLayout.setVerticalGroup(
            pnlPreviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPreviewLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnInHoaDon.setText("In hóa đơn");
        btnInHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInHoaDonActionPerformed(evt);
            }
        });

        btnLuuTep.setText("Lưu ra tệp (.txt)");
        btnLuuTep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuTepActionPerformed(evt);
            }
        });

        btnQuayLai.setText("Quay lại");
        btnQuayLai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuayLaiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlPreview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnQuayLai)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLuuTep)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnInHoaDon)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlPreview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInHoaDon)
                    .addComponent(btnLuuTep)
                    .addComponent(btnQuayLai))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboDonNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboDonNhapActionPerformed
        if (!isUpdatingCombo) {
            renderSelectedInvoice();
        }
    }//GEN-LAST:event_cboDonNhapActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        DonNhap current = getSelectedDonNhap();
        refreshData(current != null ? current.getMaDonNhap() : null);
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnInHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInHoaDonActionPerformed
        DonNhap dn = getSelectedDonNhap();
        if (dn == null) {
            UIHelper.showWarning(this, "Vui lòng chọn đơn nhập hàng để in hóa đơn.");
            return;
        }
        try {
            MessageFormat header = new MessageFormat("Hóa đơn nhập hàng - " + dn.getMaDonNhap());
            MessageFormat footer = new MessageFormat("Trang {0}");
            boolean completed = txtHoaDon.print(header, footer);
            if (completed) {
                UIHelper.showInfo(this, "Đã hoàn tất in hóa đơn '" + dn.getMaDonNhap() + "'.");
            }
        } catch (PrinterException ex) {
            UIHelper.handleException(this, ex, "in hóa đơn nhập hàng");
        }
    }//GEN-LAST:event_btnInHoaDonActionPerformed

    private void btnLuuTepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuTepActionPerformed
        DonNhap dn = getSelectedDonNhap();
        if (dn == null) {
            UIHelper.showWarning(this, "Vui lòng chọn đơn nhập hàng để lưu hóa đơn.");
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Lưu hóa đơn nhập hàng");
        chooser.setSelectedFile(new File("hoa_don_nhap_" + dn.getMaDonNhap() + ".txt"));
        chooser.setFileFilter(new FileNameExtensionFilter("Text file (*.txt)", "txt"));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".txt")) {
                file = new File(file.getParentFile(), file.getName() + ".txt");
            }
            try {
                Files.writeString(file.toPath(), txtHoaDon.getText(), StandardCharsets.UTF_8);
                UIHelper.showInfo(this, "Đã lưu hóa đơn ra tệp:\n" + file.getAbsolutePath());
            } catch (IOException ex) {
                UIHelper.showWarning(this, "Không thể lưu tệp hóa đơn: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_btnLuuTepActionPerformed

    private void btnQuayLaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuayLaiActionPerformed
        dispose();
    }//GEN-LAST:event_btnQuayLaiActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new InHoaDonNhapFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnInHoaDon;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnLuuTep;
    private javax.swing.JButton btnQuayLai;
    private javax.swing.JComboBox<String> cboDonNhap;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlPreview;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTextArea txtHoaDon;
    // End of variables declaration//GEN-END:variables
}
