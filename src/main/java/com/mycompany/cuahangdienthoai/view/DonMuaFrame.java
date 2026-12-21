package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.model.DonMua;
import com.mycompany.cuahangdienthoai.model.KhachHang;
import com.mycompany.cuahangdienthoai.model.SanPham;
import com.mycompany.cuahangdienthoai.service.DonMuaService;
import com.mycompany.cuahangdienthoai.service.KhachHangService;
import com.mycompany.cuahangdienthoai.service.SanPhamService;
import com.mycompany.cuahangdienthoai.util.Validator;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * JFrame Form quản lý Đơn khách mua hàng ({@code don_khach_mua_hang}).
 */
public class DonMuaFrame extends javax.swing.JFrame {

    private static final String KHACH_LE_ITEM = "(Không chọn - Khách lẻ)";

    private final DonMuaService donMuaService = new DonMuaService();
    private final SanPhamService sanPhamService = new SanPhamService();
    private final KhachHangService khachHangService = new KhachHangService();
    private final Runnable onDataChanged;

    public DonMuaFrame() {
        this(null);
    }

    public DonMuaFrame(Runnable onDataChanged) {
        this.onDataChanged = onDataChanged;
        initComponents();
        setLocationRelativeTo(null);
        UIHelper.configureTable(tblDonMua);
        UIHelper.setNumericColumnComparators(tblDonMua, 3);
        UIHelper.setMoneyColumnComparators(tblDonMua, 4);
        txtNgayMua.setText(LocalDate.now().format(Validator.DATE_FORMATTER));

        tblDonMua.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDonMua.getSelectedRow() >= 0) {
                int row = tblDonMua.convertRowIndexToModel(tblDonMua.getSelectedRow());
                DefaultTableModel model = (DefaultTableModel) tblDonMua.getModel();
                txtMaDonMua.setText(String.valueOf(model.getValueAt(row, 0)));
                Object maKhObj = model.getValueAt(row, 1);
                String maKh = maKhObj == null ? "" : maKhObj.toString();
                if (maKh.isBlank()) {
                    cboKhachHang.setSelectedIndex(0);
                } else {
                    UIHelper.selectComboByCode(cboKhachHang, maKh);
                }
                UIHelper.selectComboByCode(cboSanPham, String.valueOf(model.getValueAt(row, 2)));
                txtSoLuong.setText(String.valueOf(model.getValueAt(row, 3)));
                txtThanhTien.setText(String.valueOf(model.getValueAt(row, 4)).replace("đ", "").trim());
                txtNgayMua.setText(String.valueOf(model.getValueAt(row, 5)));
                txtMaDonMua.setEditable(false);
            }
        });
        refreshData();
    }

    public final void refreshData() {
        try {
            cboKhachHang.removeAllItems();
            cboKhachHang.addItem(KHACH_LE_ITEM);
            for (KhachHang kh : khachHangService.layTatCa()) {
                cboKhachHang.addItem(kh.toString());
            }

            cboSanPham.removeAllItems();
            for (SanPham sp : sanPhamService.layTatCa()) {
                cboSanPham.addItem(sp.toString());
            }

            fillTable(donMuaService.layTatCa());
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tải danh sách đơn mua hàng");
        }
    }

    private void fillTable(List<DonMua> list) {
        DefaultTableModel model = (DefaultTableModel) tblDonMua.getModel();
        model.setRowCount(0);
        for (DonMua dm : list) {
            model.addRow(new Object[]{
                    dm.getMaDonMua(),
                    dm.getMaKhachHang() == null ? "" : dm.getMaKhachHang(),
                    dm.getMaSanPham(),
                    dm.getSoLuong(),
                    Validator.formatMoney(dm.getThanhTien()),
                    dm.getNgayMuaHang() == null ? "" : dm.getNgayMuaHang().format(Validator.DATE_FORMATTER)
            });
        }
    }

    private DonMua readForm(boolean checkCode) throws SQLException {
        String maDon = checkCode
                ? Validator.requireCode(txtMaDonMua.getText(), "Mã đơn mua")
                : Validator.requireNonBlank(txtMaDonMua.getText(), "Mã đơn mua");

        Object khItem = cboKhachHang.getSelectedItem();
        String maKh = null;
        if (khItem != null && !KHACH_LE_ITEM.equals(khItem.toString())) {
            maKh = UIHelper.extractCode(khItem.toString());
        }

        Object spItem = cboSanPham.getSelectedItem();
        if (spItem == null || spItem.toString().isBlank()) {
            throw new IllegalArgumentException("Vui lòng chọn sản phẩm.");
        }
        String maSp = UIHelper.extractCode(spItem.toString());
        int soLuong = Validator.requirePositiveInt(txtSoLuong.getText(), "Số lượng");

        BigDecimal thanhTien;
        if (txtThanhTien.getText().trim().isEmpty()) {
            thanhTien = donMuaService.tinhThanhTien(maSp, soLuong);
            txtThanhTien.setText(Validator.formatMoneyNumber(thanhTien));
        } else {
            thanhTien = Validator.requireNonNegativeMoney(txtThanhTien.getText(), "Thành tiền");
        }

        LocalDate ngayMua = Validator.requireDate(txtNgayMua.getText(), "Ngày mua hàng");
        return new DonMua(maDon, maKh, maSp, soLuong, thanhTien, ngayMua);
    }

    private void resetAndReload() {
        txtMaDonMua.setText("");
        txtSoLuong.setText("");
        txtThanhTien.setText("");
        txtNgayMua.setText(LocalDate.now().format(Validator.DATE_FORMATTER));
        txtMaDonMua.setEditable(true);
        tblDonMua.clearSelection();
        refreshData();
        txtMaDonMua.requestFocusInWindow();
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
        txtMaDonMua = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cboKhachHang = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cboSanPham = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtThanhTien = new javax.swing.JTextField();
        btnTinhTien = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtNgayMua = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnXuatCsv = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        btnHienTatCa = new javax.swing.JButton();
        jScrollPaneTable = new javax.swing.JScrollPane();
        tblDonMua = new javax.swing.JTable();
        btnXuatHD = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quản lý Đơn khách mua hàng");

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin đơn khách mua hàng"));

        jLabel1.setText("Mã đơn mua (*):");

        jLabel2.setText("Khách hàng:");

        jLabel3.setText("Sản phẩm (*):");

        jLabel4.setText("Số lượng (*):");

        jLabel5.setText("Thành tiền (*):");

        btnTinhTien.setText("Tự tính");
        btnTinhTien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTinhTienActionPerformed(evt);
            }
        });

        jLabel6.setText("Ngày mua (yyyy-MM-dd) (*):");

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaDonMua)
                    .addComponent(cboKhachHang, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cboSanPham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtSoLuong)
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addComponent(txtThanhTien)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTinhTien))
                    .addComponent(txtNgayMua))
                .addContainerGap())
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaDonMua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cboKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cboSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtThanhTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTinhTien))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtNgayMua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        jLabel7.setText("Tìm kiếm:");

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

        tblDonMua.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã đơn mua", "Mã khách hàng", "Mã sản phẩm", "Số lượng", "Thành tiền", "Ngày mua hàng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneTable.setViewportView(tblDonMua);

        btnXuatHD.setText("Xuất HD");
        btnXuatHD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatHDActionPerformed(evt);
            }
        });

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
                        .addComponent(btnXuatHD)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7)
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
                .addGap(12, 12, 12)
                .addComponent(pnlForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnLamMoi)
                    .addComponent(btnXuatCsv)
                    .addComponent(jLabel7)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTim)
                    .addComponent(btnHienTatCa)
                    .addComponent(btnXuatHD))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnTinhTienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTinhTienActionPerformed
        try {
            Object spItem = cboSanPham.getSelectedItem();
            if (spItem == null) {
                UIHelper.showWarning(this, "Vui lòng chọn sản phẩm trước.");
                return;
            }
            String maSp = UIHelper.extractCode(spItem.toString());
            int sl = Validator.requirePositiveInt(txtSoLuong.getText(), "Số lượng");
            BigDecimal thanhTien = donMuaService.tinhThanhTien(maSp, sl);
            txtThanhTien.setText(Validator.formatMoneyNumber(thanhTien));
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "tính thành tiền");
        }
    }//GEN-LAST:event_btnTinhTienActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        try {
            DonMua dm = readForm(true);
            donMuaService.taoDonMua(dm);
            UIHelper.showInfo(this, "Thêm đơn mua '" + dm.getMaDonMua() + "' thành công và đã cập nhật tồn kho.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "thêm đơn mua hàng");
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (txtMaDonMua.isEditable() && txtMaDonMua.getText().trim().isEmpty()) {
            UIHelper.showWarning(this, "Vui lòng chọn một đơn mua trong bảng để sửa.");
            return;
        }
        try {
            DonMua dm = readForm(false);
            donMuaService.suaDonMua(dm);
            UIHelper.showInfo(this, "Cập nhật đơn mua '" + dm.getMaDonMua() + "' thành công.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "cập nhật đơn mua hàng");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        String ma = txtMaDonMua.getText().trim();
        if (ma.isEmpty()) {
            UIHelper.showWarning(this, "Vui lòng chọn đơn mua cần xóa trong bảng.");
            return;
        }
        if (!UIHelper.confirmDelete(this, "đơn mua '" + ma + "' (sẽ hoàn trả số lượng về kho)")) {
            return;
        }
        try {
            donMuaService.xoaDonMua(ma);
            UIHelper.showInfo(this, "Đã xóa đơn mua '" + ma + "' và hoàn trả tồn kho.");
            resetAndReload();
            notifyChanged();
        } catch (Exception ex) {
            UIHelper.handleException(this, ex, "xóa đơn mua hàng");
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        resetAndReload();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnXuatCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatCsvActionPerformed
        UIHelper.exportTableWithChooser(this, tblDonMua, "don_khach_mua_hang");
    }//GEN-LAST:event_btnXuatCsvActionPerformed
       
    
    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        try {
            fillTable(donMuaService.timKiem(txtTimKiem.getText()));
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tìm kiếm đơn mua hàng");
        }
    }//GEN-LAST:event_btnTimActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        btnTimActionPerformed(evt);
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnHienTatCaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHienTatCaActionPerformed
        txtTimKiem.setText("");
        refreshData();
    }//GEN-LAST:event_btnHienTatCaActionPerformed

    private void btnXuatHDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatHDActionPerformed
                        

    int selectedRow = tblDonMua.getSelectedRow();

    if (selectedRow == -1) {
        UIHelper.showWarning(this,
                "Vui lòng chọn đơn mua hàng cần xuất hóa đơn!");
        return;
    }

    // Chuyển chỉ số dòng về đúng dòng dữ liệu
    int row = tblDonMua.convertRowIndexToModel(selectedRow);

    DefaultTableModel model =
            (DefaultTableModel) tblDonMua.getModel();

    // Lấy mã đơn mua
    String maDon = String.valueOf(model.getValueAt(row, 0));

    // Mở giao diện hóa đơn
    Hoadon hoaDon = new Hoadon(maDon);
    hoaDon.setVisible(true);

// TODO add your handling code here:
    }//GEN-LAST:event_btnXuatHDActionPerformed


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new DonMuaFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHienTatCa;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnTinhTien;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXuatCsv;
    private javax.swing.JButton btnXuatHD;
    private javax.swing.JComboBox<String> cboKhachHang;
    private javax.swing.JComboBox<String> cboSanPham;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JTable tblDonMua;
    private javax.swing.JTextField txtMaDonMua;
    private javax.swing.JTextField txtNgayMua;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtThanhTien;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables

}
