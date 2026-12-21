package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.model.KhoHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.service.KhoHangService;
import com.mycompany.cuahangdienthoai.service.SanPhamService;
import com.mycompany.cuahangdienthoai.util.Validator;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * JFrame Form quản lý Kho hàng ({@code kho_hang}).
 */
public class KhoHangFrame extends javax.swing.JFrame {

    private final KhoHangService khoHangService = new KhoHangService();
    private final SanPhamService sanPhamService = new SanPhamService();
    private final Runnable onDataChanged;

    public KhoHangFrame() {
        this(null);
    }

    public KhoHangFrame(Runnable onDataChanged) {
        this.onDataChanged = onDataChanged;
        initComponents();
        setLocationRelativeTo(null);
        UIHelper.configureTable(tblKhoHang);
        UIHelper.setNumericColumnComparators(tblKhoHang, 2);
        tblKhoHang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblKhoHang.getSelectedRow() >= 0) {
                int row = tblKhoHang.convertRowIndexToModel(tblKhoHang.getSelectedRow());
                DefaultTableModel model = (DefaultTableModel) tblKhoHang.getModel();
                UIHelper.selectComboByCode(cboSanPham, String.valueOf(model.getValueAt(row, 0)));
                txtTenSanPham.setText(String.valueOf(model.getValueAt(row, 1)));
                txtSoLuong.setText(String.valueOf(model.getValueAt(row, 2)));
                cboSanPham.setEnabled(false);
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
            syncTenSanPhamFromCombo();
            fillTable(khoHangService.layTatCa());
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tải dữ liệu kho hàng");
        }
    }

    private void syncTenSanPhamFromCombo() {
        Object selected = cboSanPham.getSelectedItem();
        if (selected == null) {
            return;
        }
        String text = selected.toString();
        int idx = text.indexOf(" - ");
        if (idx >= 0) {
            txtTenSanPham.setText(text.substring(idx + 3).trim());
        }
    }

    private void fillTable(List<KhoHang> list) {
        DefaultTableModel model = (DefaultTableModel) tblKhoHang.getModel();
        model.setRowCount(0);
        for (KhoHang kho : list) {
            model.addRow(new Object[]{
                    kho.getMaSanPham(),
                    kho.getTenSanPham(),
                    kho.getSoLuong()
            });
        }
    }

    private KhoHang readForm() {
        Object selected = cboSanPham.getSelectedItem();
        if (selected == null || selected.toString().isBlank()) {
            throw new IllegalArgumentException("Vui lòng chọn Mã sản phẩm (hãy tạo sản phẩm trước nếu danh sách trống).");
        }
        String ma = UIHelper.extractCode(selected.toString());
        String ten = Validator.requireNonBlank(txtTenSanPham.getText(), "Tên sản phẩm");
        int sl = Validator.requireNonNegativeInt(txtSoLuong.getText(), "Số lượng");
        return new KhoHang(ma, ten, sl);
    }

    private void resetAndReload() {
        txtSoLuong.setText("");
        cboSanPham.setEnabled(true);
        tblKhoHang.clearSelection();
        refreshData();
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
        cboSanPham = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtTenSanPham = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnXuatCsv = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        btnHienTatCa = new javax.swing.JButton();
        jScrollPaneTable = new javax.swing.JScrollPane();
        tblKhoHang = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quản lý Kho hàng");

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin tồn kho sản phẩm"));

        jLabel1.setText("Mã sản phẩm (*):");

        cboSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboSanPhamActionPerformed(evt);
            }
        });

        jLabel2.setText("Tên sản phẩm (*):");

        jLabel3.setText("Số lượng (*):");

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cboSanPham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtTenSanPham)
                    .addComponent(txtSoLuong))
                .addContainerGap())
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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

        jLabel4.setText("Tìm kiếm:");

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

        tblKhoHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã sản phẩm", "Tên sản phẩm", "Số lượng tồn"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneTable.setViewportView(tblKhoHang);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnSua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLamMoi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXuatCsv)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 144, Short.MAX_VALUE)
                        .addComponent(jLabel4)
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
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnLamMoi)
                    .addComponent(btnXuatCsv)
                    .addComponent(jLabel4)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTim)
                    .addComponent(btnHienTatCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboSanPhamActionPerformed
        syncTenSanPhamFromCombo();
    }//GEN-LAST:event_cboSanPhamActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (tblKhoHang.getSelectedRow() < 0 && cboSanPham.isEnabled()) {
            UIHelper.showWarning(this, "Vui lòng chọn một dòng trong bảng kho hàng để cập nhật.");
            return;
        }
        try {
            KhoHang kho = readForm();
            khoHangService.suaKhoHang(kho);
            UIHelper.showInfo(this, "Cập nhật tồn kho cho '" + kho.getMaSanPham() + "' thành công.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "cập nhật kho hàng");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        Object selected = cboSanPham.getSelectedItem();
        if (selected == null || tblKhoHang.getSelectedRow() < 0) {
            UIHelper.showWarning(this, "Vui lòng chọn dòng cần xóa trong bảng kho hàng.");
            return;
        }
        String ma = UIHelper.extractCode(selected.toString());
        if (!UIHelper.confirmDelete(this, "bản ghi kho hàng của sản phẩm '" + ma + "'")) {
            return;
        }
        try {
            khoHangService.xoaKhoHang(ma);
            UIHelper.showInfo(this, "Đã xóa bản ghi kho hàng của '" + ma + "'.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "xóa bản ghi kho hàng");
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        resetAndReload();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnXuatCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatCsvActionPerformed
        UIHelper.exportTableWithChooser(this, tblKhoHang, "kho_hang");
    }//GEN-LAST:event_btnXuatCsvActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        try {
            fillTable(khoHangService.timKiem(txtTimKiem.getText()));
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tìm kiếm kho hàng");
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
        java.awt.EventQueue.invokeLater(() -> new KhoHangFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHienTatCa;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatCsv;
    private javax.swing.JComboBox<String> cboSanPham;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JTable tblKhoHang;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtTenSanPham;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
