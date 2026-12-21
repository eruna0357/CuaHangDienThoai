package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.model.DonNhap;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.service.DonNhapService;
import com.mycompany.cuahangdienthoai.service.SanPhamService;
import com.mycompany.cuahangdienthoai.util.Validator;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * JFrame Form quản lý Đơn nhập hàng ({@code don_nhap_hang}).
 */
public class DonNhapFrame extends javax.swing.JFrame {

    private final DonNhapService donNhapService = new DonNhapService();
    private final SanPhamService sanPhamService = new SanPhamService();
    private final Runnable onDataChanged;

    public DonNhapFrame() {
        this(null);
    }

    public DonNhapFrame(Runnable onDataChanged) {
        this.onDataChanged = onDataChanged;
        initComponents();
        setLocationRelativeTo(null);
        UIHelper.configureTable(tblDonNhap);
        UIHelper.setNumericColumnComparators(tblDonNhap, 2);
        UIHelper.setMoneyColumnComparators(tblDonNhap, 3);
        txtNgayNhap.setText(LocalDate.now().format(Validator.DATE_FORMATTER));

        tblDonNhap.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDonNhap.getSelectedRow() >= 0) {
                int row = tblDonNhap.convertRowIndexToModel(tblDonNhap.getSelectedRow());
                DefaultTableModel model = (DefaultTableModel) tblDonNhap.getModel();
                txtMaDonNhap.setText(String.valueOf(model.getValueAt(row, 0)));
                UIHelper.selectComboByCode(cboSanPham, String.valueOf(model.getValueAt(row, 1)));
                txtSoLuong.setText(String.valueOf(model.getValueAt(row, 2)));
                txtThanhTien.setText(String.valueOf(model.getValueAt(row, 3)).replace("đ", "").trim());
                txtNgayNhap.setText(String.valueOf(model.getValueAt(row, 4)));
                txtMaDonNhap.setEditable(false);
            }
        });
        refreshData();
    }

    public final void refreshData() {
        try {
            cboSanPham.removeAllItems();
            for (SanPham sp : sanPhamService.layTatCa()) {
                cboSanPham.addItem(sp.toString());
            }
            fillTable(donNhapService.layTatCa());
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tải danh sách đơn nhập hàng");
        }
    }

    private void fillTable(List<DonNhap> list) {
        DefaultTableModel model = (DefaultTableModel) tblDonNhap.getModel();
        model.setRowCount(0);
        for (DonNhap dn : list) {
            model.addRow(new Object[]{
                    dn.getMaDonNhap(),
                    dn.getMaSanPham(),
                    dn.getSoLuong(),
                    Validator.formatMoney(dn.getThanhTien()),
                    dn.getNgayNhapHang() == null ? "" : dn.getNgayNhapHang().format(Validator.DATE_FORMATTER)
            });
        }
    }

    private DonNhap readForm(boolean checkCode) {
        String maDon = checkCode
                ? Validator.requireCode(txtMaDonNhap.getText(), "Mã đơn nhập")
                : Validator.requireNonBlank(txtMaDonNhap.getText(), "Mã đơn nhập");
        Object spItem = cboSanPham.getSelectedItem();
        if (spItem == null || spItem.toString().isBlank()) {
            throw new IllegalArgumentException("Vui lòng chọn sản phẩm.");
        }
        String maSp = UIHelper.extractCode(spItem.toString());
        int soLuong = Validator.requirePositiveInt(txtSoLuong.getText(), "Số lượng");
        BigDecimal thanhTien = Validator.requireNonNegativeMoney(txtThanhTien.getText(), "Thành tiền");
        LocalDate ngayNhap = Validator.requireDate(txtNgayNhap.getText(), "Ngày nhập hàng");
        return new DonNhap(maDon, maSp, soLuong, thanhTien, ngayNhap);
    }

    private void resetAndReload() {
        txtMaDonNhap.setText("");
        txtSoLuong.setText("");
        txtThanhTien.setText("");
        txtNgayNhap.setText(LocalDate.now().format(Validator.DATE_FORMATTER));
        txtMaDonNhap.setEditable(true);
        tblDonNhap.clearSelection();
        refreshData();
        txtMaDonNhap.requestFocusInWindow();
    }

    private void notifyChanged() {
        if (onDataChanged != null) {
            onDataChanged.run();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlForm = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtMaDonNhap = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cboSanPham = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtThanhTien = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtNgayNhap = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnXuatCsv = new javax.swing.JButton();
        btnInHoaDon = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        btnHienTatCa = new javax.swing.JButton();
        jScrollPaneTable = new javax.swing.JScrollPane();
        tblDonNhap = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quản lý Đơn nhập hàng");

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin đơn nhập hàng"));

        jLabel1.setText("Mã đơn nhập (*):");

        jLabel2.setText("Sản phẩm (*):");

        jLabel3.setText("Số lượng (*):");

        jLabel4.setText("Thành tiền (*):");

        jLabel5.setText("Ngày nhập (yyyy-MM-dd) (*):");

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaDonNhap)
                    .addComponent(cboSanPham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtSoLuong)
                    .addComponent(txtThanhTien)
                    .addComponent(txtNgayNhap))
                .addContainerGap())
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaDonNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cboSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtThanhTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNgayNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        btnXuatCsv.setText("Xuất CSV");
        btnXuatCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatCsvActionPerformed(evt);
            }
        });

        btnInHoaDon.setText("In hóa đơn");
        btnInHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInHoaDonActionPerformed(evt);
            }
        });

        jLabel6.setText("Tìm kiếm:");

        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        btnTim.setText("Tìm");
        btnTim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimActionPerformed(evt);
            }
        });

        btnHienTatCa.setText("Hiện tất cả");
        btnHienTatCa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHienTatCaActionPerformed(evt);
            }
        });

        tblDonNhap.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã đơn nhập", "Mã sản phẩm", "Số lượng", "Thành tiền", "Ngày nhập hàng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneTable.setViewportView(tblDonNhap);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnThem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLamMoi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXuatCsv)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnInHoaDon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTim)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHienTatCa))
                    .addComponent(jScrollPaneTable))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnLamMoi)
                    .addComponent(btnXuatCsv)
                    .addComponent(btnInHoaDon)
                    .addComponent(jLabel6)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTim)
                    .addComponent(btnHienTatCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        try {
            DonNhap dn = readForm(true);
            donNhapService.taoDonNhap(dn);
            UIHelper.showInfo(this, "Thêm đơn nhập '" + dn.getMaDonNhap() + "' thành công và đã cộng vào kho hàng.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "thêm đơn nhập hàng");
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (txtMaDonNhap.isEditable() && txtMaDonNhap.getText().trim().isEmpty()) {
            UIHelper.showWarning(this, "Vui lòng chọn một đơn nhập trong bảng để sửa.");
            return;
        }
        try {
            DonNhap dn = readForm(false);
            donNhapService.suaDonNhap(dn);
            UIHelper.showInfo(this, "Cập nhật đơn nhập '" + dn.getMaDonNhap() + "' thành công.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "cập nhật đơn nhập hàng");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        String ma = txtMaDonNhap.getText().trim();
        if (ma.isEmpty()) {
            UIHelper.showWarning(this, "Vui lòng chọn đơn nhập cần xóa trong bảng.");
            return;
        }
        if (!UIHelper.confirmDelete(this, "đơn nhập '" + ma + "' (sẽ trừ lại số lượng trong kho)")) {
            return;
        }
        try {
            donNhapService.xoaDonNhap(ma);
            UIHelper.showInfo(this, "Đã xóa đơn nhập '" + ma + "' và cập nhật lại kho hàng.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "xóa đơn nhập hàng");
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        resetAndReload();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnXuatCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatCsvActionPerformed
        UIHelper.exportTableWithChooser(this, tblDonNhap, "don_nhap_hang");
    }//GEN-LAST:event_btnXuatCsvActionPerformed

    private void btnInHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInHoaDonActionPerformed
        String selectedMaDon = null;
        int selectedRow = tblDonNhap.getSelectedRow();
        if (selectedRow >= 0) {
            int modelRow = tblDonNhap.convertRowIndexToModel(selectedRow);
            selectedMaDon = String.valueOf(tblDonNhap.getModel().getValueAt(modelRow, 0));
        } else if (!txtMaDonNhap.getText().trim().isEmpty()) {
            selectedMaDon = txtMaDonNhap.getText().trim();
        }
        InHoaDonNhapFrame invoiceFrame = new InHoaDonNhapFrame(this, selectedMaDon);
        this.setVisible(false);
        invoiceFrame.setVisible(true);
    }//GEN-LAST:event_btnInHoaDonActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        try {
            fillTable(donNhapService.timKiem(txtTimKiem.getText()));
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tìm kiếm đơn nhập hàng");
        }
    }//GEN-LAST:event_btnTimActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        btnTimActionPerformed(evt);
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnHienTatCaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHienTatCaActionPerformed
        txtTimKiem.setText("");
        refreshData();
    }//GEN-LAST:event_btnHienTatCaActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new DonNhapFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHienTatCa;
    private javax.swing.JButton btnInHoaDon;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatCsv;
    private javax.swing.JComboBox<String> cboSanPham;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JTable tblDonNhap;
    private javax.swing.JTextField txtMaDonNhap;
    private javax.swing.JTextField txtNgayNhap;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtThanhTien;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
