package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.service.ThongKeService;
import com.mycompany.cuahangdienthoai.util.Validator;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * JFrame Form Thống kê tổng hợp bằng SQL (COUNT, SUM, GROUP BY).
 */
public class ThongKeFrame extends javax.swing.JFrame {

    private final ThongKeService thongKeService = new ThongKeService();

    public ThongKeFrame() {
        initComponents();
        setLocationRelativeTo(null);
        UIHelper.configureTable(tblThongKe);
        UIHelper.setNumericColumnComparators(tblThongKe, 2, 3, 5);
        UIHelper.setMoneyColumnComparators(tblThongKe, 4);
        refreshData();
    }

    public final void refreshData() {
        try {
            ThongKeService.TongQuan tq = thongKeService.layTongQuan();
            lblSanPham.setText(String.valueOf(tq.soSanPham()));
            lblTonKho.setText(String.valueOf(tq.tongTonKho()));
            lblKhachHang.setText(String.valueOf(tq.soKhachHang()));
            lblDoanhThu.setText(Validator.formatMoney(tq.tongDoanhThu()));
            lblChiPhiNhap.setText(Validator.formatMoney(tq.tongChiPhiNhap()));

            List<ThongKeService.ThongKeSanPham> list = thongKeService.thongKeTheoSanPham();
            DefaultTableModel model = (DefaultTableModel) tblThongKe.getModel();
            model.setRowCount(0);
            for (ThongKeService.ThongKeSanPham row : list) {
                model.addRow(new Object[]{
                        row.maSanPham(),
                        row.tenSanPham(),
                        row.tonKho(),
                        row.tongSoLuongBan(),
                        Validator.formatMoney(row.tongDoanhThu()),
                        row.tongSoLuongNhap()
                });
            }
        } catch (SQLException ex) {
            UIHelper.handleException(this, ex, "tải dữ liệu thống kê");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSanPham = new javax.swing.JPanel();
        lblSanPham = new javax.swing.JLabel();
        pnlTonKho = new javax.swing.JPanel();
        lblTonKho = new javax.swing.JLabel();
        pnlKhachHang = new javax.swing.JPanel();
        lblKhachHang = new javax.swing.JLabel();
        pnlDoanhThu = new javax.swing.JPanel();
        lblDoanhThu = new javax.swing.JLabel();
        pnlChiPhiNhap = new javax.swing.JPanel();
        lblChiPhiNhap = new javax.swing.JLabel();
        btnCapNhat = new javax.swing.JButton();
        btnXuatCsv = new javax.swing.JButton();
        jScrollPaneTable = new javax.swing.JScrollPane();
        tblThongKe = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Thống kê Doanh thu & Tồn kho");

        pnlSanPham.setBorder(javax.swing.BorderFactory.createTitledBorder("Tổng sản phẩm"));

        lblSanPham.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSanPham.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSanPham.setText("0");

        javax.swing.GroupLayout pnlSanPhamLayout = new javax.swing.GroupLayout(pnlSanPham);
        pnlSanPham.setLayout(pnlSanPhamLayout);
        pnlSanPhamLayout.setHorizontalGroup(
            pnlSanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblSanPham, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
        );
        pnlSanPhamLayout.setVerticalGroup(
            pnlSanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblSanPham, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        pnlTonKho.setBorder(javax.swing.BorderFactory.createTitledBorder("Tổng tồn kho"));

        lblTonKho.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTonKho.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTonKho.setText("0");

        javax.swing.GroupLayout pnlTonKhoLayout = new javax.swing.GroupLayout(pnlTonKho);
        pnlTonKho.setLayout(pnlTonKhoLayout);
        pnlTonKhoLayout.setHorizontalGroup(
            pnlTonKhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblTonKho, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
        );
        pnlTonKhoLayout.setVerticalGroup(
            pnlTonKhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblTonKho, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        pnlKhachHang.setBorder(javax.swing.BorderFactory.createTitledBorder("Tổng khách hàng"));

        lblKhachHang.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblKhachHang.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblKhachHang.setText("0");

        javax.swing.GroupLayout pnlKhachHangLayout = new javax.swing.GroupLayout(pnlKhachHang);
        pnlKhachHang.setLayout(pnlKhachHangLayout);
        pnlKhachHangLayout.setHorizontalGroup(
            pnlKhachHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblKhachHang, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
        );
        pnlKhachHangLayout.setVerticalGroup(
            pnlKhachHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblKhachHang, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        pnlDoanhThu.setBorder(javax.swing.BorderFactory.createTitledBorder("Tổng doanh thu"));

        lblDoanhThu.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblDoanhThu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDoanhThu.setText("0đ");

        javax.swing.GroupLayout pnlDoanhThuLayout = new javax.swing.GroupLayout(pnlDoanhThu);
        pnlDoanhThu.setLayout(pnlDoanhThuLayout);
        pnlDoanhThuLayout.setHorizontalGroup(
            pnlDoanhThuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDoanhThu, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
        );
        pnlDoanhThuLayout.setVerticalGroup(
            pnlDoanhThuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDoanhThu, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        pnlChiPhiNhap.setBorder(javax.swing.BorderFactory.createTitledBorder("Tổng chi phí nhập"));

        lblChiPhiNhap.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblChiPhiNhap.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblChiPhiNhap.setText("0đ");

        javax.swing.GroupLayout pnlChiPhiNhapLayout = new javax.swing.GroupLayout(pnlChiPhiNhap);
        pnlChiPhiNhap.setLayout(pnlChiPhiNhapLayout);
        pnlChiPhiNhapLayout.setHorizontalGroup(
            pnlChiPhiNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblChiPhiNhap, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
        );
        pnlChiPhiNhapLayout.setVerticalGroup(
            pnlChiPhiNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblChiPhiNhap, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        btnCapNhat.setText("Cập nhật thống kê");
        btnCapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCapNhatActionPerformed(evt);
            }
        });

        btnXuatCsv.setText("Xuất báo cáo CSV");
        btnXuatCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatCsvActionPerformed(evt);
            }
        });

        tblThongKe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã sản phẩm", "Tên sản phẩm", "Tồn kho", "Tổng SL bán", "Doanh thu", "Tổng SL nhập"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneTable.setViewportView(tblThongKe);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlSanPham, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlTonKho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlKhachHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlDoanhThu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlChiPhiNhap, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCapNhat)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXuatCsv))
                    .addComponent(jScrollPaneTable))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlTonKho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlChiPhiNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCapNhat)
                    .addComponent(btnXuatCsv))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCapNhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapNhatActionPerformed
        refreshData();
    }//GEN-LAST:event_btnCapNhatActionPerformed

    private void btnXuatCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatCsvActionPerformed
        UIHelper.exportTableWithChooser(this, tblThongKe, "thong_ke_san_pham");
    }//GEN-LAST:event_btnXuatCsvActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ThongKeFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnXuatCsv;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JLabel lblChiPhiNhap;
    private javax.swing.JLabel lblDoanhThu;
    private javax.swing.JLabel lblKhachHang;
    private javax.swing.JLabel lblSanPham;
    private javax.swing.JLabel lblTonKho;
    private javax.swing.JPanel pnlChiPhiNhap;
    private javax.swing.JPanel pnlDoanhThu;
    private javax.swing.JPanel pnlKhachHang;
    private javax.swing.JPanel pnlSanPham;
    private javax.swing.JPanel pnlTonKho;
    private javax.swing.JTable tblThongKe;
    // End of variables declaration//GEN-END:variables
}
