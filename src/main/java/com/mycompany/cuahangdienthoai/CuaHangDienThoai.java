package com.mycompany.cuahangdienthoai;

import com.mycompany.cuahangdienthoai.view.DangNhapFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class CuaHangDienThoai {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ignored) {
                // Sử dụng giao diện mặc định nếu không hỗ trợ
            }

            new DangNhapFrame().setVisible(true);
        });
    }
}