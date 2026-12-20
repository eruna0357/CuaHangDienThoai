package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.util.DBConnection;
import com.mycompany.cuahangdienthoai.model.Taikhoan;
import com.mycompany.cuahangdienthoai.util.DatabaseInitializer;
import java.awt.Color;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.swing.JFrame;

/**
 * Cửa sổ chính (JFrame Form) điều hướng tới các JFrame Form phân hệ nghiệp vụ.
 */
public class MainFrame extends javax.swing.JFrame {

    private final Map<Class<? extends JFrame>, JFrame> openFrames = new HashMap<>();

    public MainFrame() {
        initComponents();
        setLocationRelativeTo(null);
        initializeDatabaseConnection();
    }

    public final void initializeDatabaseConnection() {
        try {
            DatabaseInitializer.initializeDatabase();
            lblStatus.setForeground(new Color(0, 128, 0));
            lblStatus.setText("Đã kết nối XAMPP MySQL: "
                    + DBConnection.getHost() + ":" + DBConnection.getPort()
                    + " / CSDL: " + DBConnection.getDatabaseName());
            refreshAllOpenFrames();
        } catch (SQLException ex) {
            lblStatus.setForeground(Color.RED);
            lblStatus.setText("Chưa kết nối được XAMPP MySQL ("
                    + DBConnection.getHost() + ":" + DBConnection.getPort() + ")");
            UIHelper.handleException(this, ex, "khởi tạo và kết nối CSDL");
        }
    }

    public void refreshAllOpenFrames() {
        for (JFrame frame : openFrames.values()) {
            if (frame != null && frame.isDisplayable()) {
                if (frame instanceof KhachHangFrame f) {
                    f.refreshData();
                } else if (frame instanceof SanPhamFrame f) {
                    f.refreshData();
                } else if (frame instanceof KhoHangFrame f) {
                    f.refreshData();
                } else if (frame instanceof DonMuaFrame f) {
                    f.refreshData();
                } else if (frame instanceof DonNhapFrame f) {
                    f.refreshData();
                } else if (frame instanceof ThongKeFrame f) {
                    f.refreshData();
                }
            }
        }
    }
    private Taikhoan taiKhoan;
    public MainFrame(Taikhoan taiKhoan) {
    this();
    this.taiKhoan = taiKhoan;
}

    private <T extends JFrame> void openChildFrame(Class<T> clazz, Supplier<T> factory) {
        JFrame existing = openFrames.get(clazz);
        if (existing != null && existing.isDisplayable()) {
            existing.setVisible(true);
            existing.toFront();
            existing.requestFocus();
            refreshAllOpenFrames();
            return;
        }
        T created = factory.get();
        openFrames.put(clazz, created);
        created.setVisible(true);
        
    }
    private Taikhoan taiKhoan;
    public MainFrame(Taikhoan taiKhoan) {
    this();
    this.taiKhoan = taiKhoan;
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlMenu = new javax.swing.JPanel();
        btnKhachHang = new javax.swing.JButton();
        btnSanPham = new javax.swing.JButton();
        btnKhoHang = new javax.swing.JButton();
        btnDonMua = new javax.swing.JButton();
        btnDonNhap = new javax.swing.JButton();
        btnThongKe = new javax.swing.JButton();
        btnCauHinh = new javax.swing.JButton();
        btnKhoiTaoCsdl = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        mnuHeThong = new javax.swing.JMenu();
        mniKhoiTao = new javax.swing.JMenuItem();
        mniCauHinh = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mniThoat = new javax.swing.JMenuItem();
        mnuPhanHe = new javax.swing.JMenu();
        mniKhachHang = new javax.swing.JMenuItem();
        mniSanPham = new javax.swing.JMenuItem();
        mniKhoHang = new javax.swing.JMenuItem();
        mniDonMua = new javax.swing.JMenuItem();
        mniDonNhap = new javax.swing.JMenuItem();
        mniThongKe = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý Cửa hàng Điện thoại - JDBC / XAMPP");

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("Chọn phân hệ nghiệp vụ để mở JFrame Form quản lý dữ liệu SQL");

        pnlMenu.setBorder(javax.swing.BorderFactory.createTitledBorder("Danh mục phân hệ"));

        btnKhachHang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnKhachHang.setText("Khách hàng");
        btnKhachHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKhachHangActionPerformed(evt);
            }
        });

        btnSanPham.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSanPham.setText("Sản phẩm");
        btnSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSanPhamActionPerformed(evt);
            }
        });

        btnKhoHang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnKhoHang.setText("Kho hàng");
        btnKhoHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKhoHangActionPerformed(evt);
            }
        });

        btnDonMua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDonMua.setText("Đơn mua hàng");
        btnDonMua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDonMuaActionPerformed(evt);
            }
        });

        btnDonNhap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDonNhap.setText("Đơn nhập hàng");
        btnDonNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDonNhapActionPerformed(evt);
            }
        });

        btnThongKe.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThongKe.setText("Thống kê");
        btnThongKe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThongKeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMenuLayout.createSequentialGroup()
                        .addComponent(btnKhachHang, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSanPham, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnKhoHang, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE))
                    .addGroup(pnlMenuLayout.createSequentialGroup()
                        .addComponent(btnDonMua, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDonNhap, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnThongKe, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKhoHang, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDonMua, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDonNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        btnCauHinh.setText("Cấu hình kết nối XAMPP...");
        btnCauHinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCauHinhActionPerformed(evt);
            }
        });

        btnKhoiTaoCsdl.setText("Kiểm tra & Khởi tạo CSDL");
        btnKhoiTaoCsdl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKhoiTaoCsdlActionPerformed(evt);
            }
        });

        lblStatus.setText("Đang kiểm tra kết nối XAMPP...");

        mnuHeThong.setText("Hệ thống");

        mniKhoiTao.setText("Kiểm tra & Khởi tạo CSDL trên XAMPP");
        mniKhoiTao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniKhoiTaoActionPerformed(evt);
            }
        });
        mnuHeThong.add(mniKhoiTao);

        mniCauHinh.setText("Cấu hình kết nối XAMPP...");
        mniCauHinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCauHinhActionPerformed(evt);
            }
        });
        mnuHeThong.add(mniCauHinh);
        mnuHeThong.add(jSeparator1);

        mniThoat.setText("Thoát");
        mniThoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniThoatActionPerformed(evt);
            }
        });
        mnuHeThong.add(mniThoat);

        menuBar.add(mnuHeThong);

        mnuPhanHe.setText("Phân hệ");

        mniKhachHang.setText("Khách hàng");
        mniKhachHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniKhachHangActionPerformed(evt);
            }
        });
        mnuPhanHe.add(mniKhachHang);

        mniSanPham.setText("Sản phẩm");
        mniSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniSanPhamActionPerformed(evt);
            }
        });
        mnuPhanHe.add(mniSanPham);

        mniKhoHang.setText("Kho hàng");
        mniKhoHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniKhoHangActionPerformed(evt);
            }
        });
        mnuPhanHe.add(mniKhoHang);

        mniDonMua.setText("Đơn mua hàng");
        mniDonMua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniDonMuaActionPerformed(evt);
            }
        });
        mnuPhanHe.add(mniDonMua);

        mniDonNhap.setText("Đơn nhập hàng");
        mniDonNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniDonNhapActionPerformed(evt);
            }
        });
        mnuPhanHe.add(mniDonNhap);

        mniThongKe.setText("Thống kê");
        mniThongKe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniThongKeActionPerformed(evt);
            }
        });
        mnuPhanHe.add(mniThongKe);

        menuBar.add(mnuPhanHe);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnKhoiTaoCsdl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCauHinh)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(lblStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addGap(18, 18, 18)
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKhoiTaoCsdl)
                    .addComponent(btnCauHinh))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(lblStatus)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnKhachHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKhachHangActionPerformed
        openChildFrame(KhachHangFrame.class, () -> new KhachHangFrame(this::refreshAllOpenFrames));
    }//GEN-LAST:event_btnKhachHangActionPerformed

    private void btnSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSanPhamActionPerformed
        openChildFrame(SanPhamFrame.class, () -> new SanPhamFrame(this::refreshAllOpenFrames));
    }//GEN-LAST:event_btnSanPhamActionPerformed

    private void btnKhoHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKhoHangActionPerformed
        openChildFrame(KhoHangFrame.class, () -> new KhoHangFrame(this::refreshAllOpenFrames));
    }//GEN-LAST:event_btnKhoHangActionPerformed

    private void btnDonMuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDonMuaActionPerformed
        openChildFrame(DonMuaFrame.class, () -> new DonMuaFrame(this::refreshAllOpenFrames));
    }//GEN-LAST:event_btnDonMuaActionPerformed

    private void btnDonNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDonNhapActionPerformed
        openChildFrame(DonNhapFrame.class, () -> new DonNhapFrame(this::refreshAllOpenFrames));
    }//GEN-LAST:event_btnDonNhapActionPerformed

    private void btnThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThongKeActionPerformed
        openChildFrame(ThongKeFrame.class, ThongKeFrame::new);
    }//GEN-LAST:event_btnThongKeActionPerformed

    private void btnCauHinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCauHinhActionPerformed
        openChildFrame(CauHinhXamppFrame.class, () -> new CauHinhXamppFrame(this::initializeDatabaseConnection));
    }//GEN-LAST:event_btnCauHinhActionPerformed

    private void btnKhoiTaoCsdlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKhoiTaoCsdlActionPerformed
        initializeDatabaseConnection();
    }//GEN-LAST:event_btnKhoiTaoCsdlActionPerformed

    private void mniKhoiTaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniKhoiTaoActionPerformed
        initializeDatabaseConnection();
    }//GEN-LAST:event_mniKhoiTaoActionPerformed

    private void mniCauHinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCauHinhActionPerformed
        btnCauHinhActionPerformed(evt);
    }//GEN-LAST:event_mniCauHinhActionPerformed

    private void mniThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniThoatActionPerformed
        System.exit(0);
    }//GEN-LAST:event_mniThoatActionPerformed

    private void mniKhachHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniKhachHangActionPerformed
        btnKhachHangActionPerformed(evt);
    }//GEN-LAST:event_mniKhachHangActionPerformed

    private void mniSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniSanPhamActionPerformed
        btnSanPhamActionPerformed(evt);
    }//GEN-LAST:event_mniSanPhamActionPerformed

    private void mniKhoHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniKhoHangActionPerformed
        btnKhoHangActionPerformed(evt);
    }//GEN-LAST:event_mniKhoHangActionPerformed

    private void mniDonMuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniDonMuaActionPerformed
        btnDonMuaActionPerformed(evt);
    }//GEN-LAST:event_mniDonMuaActionPerformed

    private void mniDonNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniDonNhapActionPerformed
        btnDonNhapActionPerformed(evt);
    }//GEN-LAST:event_mniDonNhapActionPerformed

    private void mniThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniThongKeActionPerformed
        btnThongKeActionPerformed(evt);
    }//GEN-LAST:event_mniThongKeActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCauHinh;
    private javax.swing.JButton btnDonMua;
    private javax.swing.JButton btnDonNhap;
    private javax.swing.JButton btnKhachHang;
    private javax.swing.JButton btnKhoHang;
    private javax.swing.JButton btnKhoiTaoCsdl;
    private javax.swing.JButton btnSanPham;
    private javax.swing.JButton btnThongKe;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem mniCauHinh;
    private javax.swing.JMenuItem mniDonMua;
    private javax.swing.JMenuItem mniDonNhap;
    private javax.swing.JMenuItem mniKhachHang;
    private javax.swing.JMenuItem mniKhoHang;
    private javax.swing.JMenuItem mniKhoiTao;
    private javax.swing.JMenuItem mniSanPham;
    private javax.swing.JMenuItem mniThoat;
    private javax.swing.JMenuItem mniThongKe;
    private javax.swing.JMenu mnuHeThong;
    private javax.swing.JMenu mnuPhanHe;
    private javax.swing.JPanel pnlMenu;
    // End of variables declaration//GEN-END:variables
}
