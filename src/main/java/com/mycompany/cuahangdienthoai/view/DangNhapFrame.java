package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.model.Taikhoan;
import com.mycompany.cuahangdienthoai.service.TaikhoanService;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import com.mycompany.cuahangdienthoai.util.DatabaseInitializer;
import java.awt.Color;
import java.awt.Cursor;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * JFrame Form đăng nhập hệ thống kèm lựa chọn phân quyền Admin / Nhân viên theo từng phân hệ.
 */
public class DangNhapFrame extends javax.swing.JFrame {

    private static final String[] PHAN_HE_CODES = {
        Taikhoan.PHAN_HE_KHACH_HANG,
        Taikhoan.PHAN_HE_SAN_PHAM,
        Taikhoan.PHAN_HE_KHO_HANG,
        Taikhoan.PHAN_HE_DON_NHAP,
        Taikhoan.PHAN_HE_DON_MUA
    };

    private final TaikhoanService taiKhoanService;
    private boolean dbReady = false;

    public DangNhapFrame() {
        taiKhoanService = new TaikhoanService();
        initComponents();
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        getRootPane().setDefaultButton(btnLogin);
        capNhatTrangThaiChonPhanHe();
        setLocationRelativeTo(null);
        khoiTaoCsdl(false);
    }

    private boolean khoiTaoCsdl(boolean showErrorDialog) {
        try {
            DatabaseInitializer.initializeDatabase();
            dbReady = true;
            lblDbStatus.setForeground(new Color(0, 128, 0));
            lblDbStatus.setText("Đã sẵn sàng kết nối XAMPP MySQL ("
                    + DBConnection.getHost() + ":" + DBConnection.getPort() + ")");
            return true;
        } catch (SQLException ex) {
            dbReady = false;
            lblDbStatus.setForeground(Color.RED);
            lblDbStatus.setText("Chưa kết nối được XAMPP MySQL ("
                    + DBConnection.getHost() + ":" + DBConnection.getPort() + ")");
            if (showErrorDialog) {
                JOptionPane.showMessageDialog(
                    this,
                    DBConnection.translateSQLException(ex, "khởi tạo cơ sở dữ liệu"),
                    "Lỗi kết nối XAMPP",
                    JOptionPane.ERROR_MESSAGE
                );
            }
            return false;
        }
    }

    private void capNhatTrangThaiChonPhanHe() {
        boolean isNhanVien = rdoNhanVien.isSelected();
        lblPhanHe.setEnabled(isNhanVien);
        cboPhanHe.setEnabled(isNhanVien);
    }

    private String getQuyenDangChon() {
        return rdoAdmin.isSelected() ? Taikhoan.QUYEN_ADMIN : Taikhoan.QUYEN_NHANVIEN;
    }

    private String getPhanHeDangChon() {
        if (rdoAdmin.isSelected()) {
            return null;
        }
        int idx = cboPhanHe.getSelectedIndex();
        if (idx >= 0 && idx < PHAN_HE_CODES.length) {
            return PHAN_HE_CODES[idx];
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpVaiTro = new javax.swing.ButtonGroup();
        pnlMain = new javax.swing.JPanel();
        pnlLogin = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        rdoAdmin = new javax.swing.JRadioButton();
        rdoNhanVien = new javax.swing.JRadioButton();
        lblPhanHe = new javax.swing.JLabel();
        cboPhanHe = new javax.swing.JComboBox<>();
        btnLogin = new javax.swing.JButton();
        lblDbStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Đăng nhập hệ thống");
        setResizable(false);

        pnlMain.setBackground(new java.awt.Color(240, 244, 248));

        pnlLogin.setBackground(new java.awt.Color(255, 255, 255));
        pnlLogin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(220, 225, 230)));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(35, 55, 80));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("ĐĂNG NHẬP");

        lblSubtitle.setForeground(new java.awt.Color(128, 128, 128));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("HỆ THỐNG QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI");

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUsername.setText("Tên đăng nhập");

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblPassword.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPassword.setText("Mật khẩu");

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblRole.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblRole.setText("Vai trò đăng nhập");

        grpVaiTro.add(rdoAdmin);
        rdoAdmin.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rdoAdmin.setSelected(true);
        rdoAdmin.setText("Admin (Toàn quyền)");
        rdoAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoAdminActionPerformed(evt);
            }
        });

        grpVaiTro.add(rdoNhanVien);
        rdoNhanVien.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rdoNhanVien.setText("Nhân viên");
        rdoNhanVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoNhanVienActionPerformed(evt);
            }
        });

        lblPhanHe.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPhanHe.setText("Bộ phận phụ trách (dành cho nhân viên)");
        lblPhanHe.setEnabled(false);

        cboPhanHe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboPhanHe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nhân viên khách hàng", "Nhân viên sản phẩm", "Nhân viên kho hàng", "Nhân viên quản lý đơn nhập", "Nhân viên quản lý đơn mua" }));
        cboPhanHe.setEnabled(false);
        cboPhanHe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboPhanHeActionPerformed(evt);
            }
        });

        btnLogin.setBackground(new java.awt.Color(41, 98, 255));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("ĐĂNG NHẬP");
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        lblDbStatus.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblDbStatus.setForeground(new java.awt.Color(128, 128, 128));
        lblDbStatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDbStatus.setText("Đang kiểm tra kết nối XAMPP...");

        javax.swing.GroupLayout pnlLoginLayout = new javax.swing.GroupLayout(pnlLogin);
        pnlLogin.setLayout(pnlLoginLayout);
        pnlLoginLayout.setHorizontalGroup(
            pnlLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLoginLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(pnlLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblUsername)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRole)
                    .addGroup(pnlLoginLayout.createSequentialGroup()
                        .addComponent(rdoAdmin)
                        .addGap(24, 24, 24)
                        .addComponent(rdoNhanVien))
                    .addComponent(lblPhanHe)
                    .addComponent(cboPhanHe, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDbStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(35, 35, 35))
        );
        pnlLoginLayout.setVerticalGroup(
            pnlLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLoginLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addGap(24, 24, 24)
                .addComponent(lblUsername)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblPassword)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblRole)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlLoginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdoAdmin)
                    .addComponent(rdoNhanVien))
                .addGap(12, 12, 12)
                .addComponent(lblPhanHe)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboPhanHe, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblDbStatus)
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(pnlLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(pnlLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rdoAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoAdminActionPerformed
        capNhatTrangThaiChonPhanHe();
    }//GEN-LAST:event_rdoAdminActionPerformed

    private void rdoNhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoNhanVienActionPerformed
        capNhatTrangThaiChonPhanHe();
    }//GEN-LAST:event_rdoNhanVienActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        xuLyDangNhap();
    }//GEN-LAST:event_btnLoginActionPerformed

    private void cboPhanHeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboPhanHeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboPhanHeActionPerformed

    private void xuLyDangNhap() {
        String tenDangNhap = txtUsername.getText().trim();
        String matKhau = new String(txtPassword.getPassword());

        if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!",
                "Thông báo",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!dbReady && !khoiTaoCsdl(true)) {
            return;
        }

        String quyenChon = getQuyenDangChon();
        String phanHeChon = getPhanHeDangChon();

        btnLogin.setEnabled(false);

        try {
            Taikhoan tk = taiKhoanService.dangNhap(tenDangNhap, matKhau, quyenChon, phanHeChon);

            if (tk != null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Đăng nhập thành công!\nXin chào " + tk.getHoTen()
                    + "\nVai trò: " + tk.getMoTaVaiTro(),
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE
                );

                MainFrame mainFrame = new MainFrame(tk);
                mainFrame.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Tên đăng nhập hoặc mật khẩu không chính xác!",
                    "Đăng nhập thất bại",
                    JOptionPane.ERROR_MESSAGE
                );
                txtPassword.setText("");
                txtPassword.requestFocus();
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Sai phân quyền đăng nhập",
                JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                DBConnection.translateSQLException(ex, "đăng nhập hệ thống"),
                "Lỗi cơ sở dữ liệu",
                JOptionPane.ERROR_MESSAGE
            );
        } finally {
            btnLogin.setEnabled(true);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new DangNhapFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JComboBox<String> cboPhanHe;
    private javax.swing.ButtonGroup grpVaiTro;
    private javax.swing.JLabel lblDbStatus;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPhanHe;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlLogin;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JRadioButton rdoAdmin;
    private javax.swing.JRadioButton rdoNhanVien;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
