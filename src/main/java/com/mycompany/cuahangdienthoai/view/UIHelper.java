package com.mycompany.cuahangdienthoai.view;

import com.mycompany.cuahangdienthoai.util.CsvExporter;
import com.mycompany.cuahangdienthoai.util.DBConnection;
import com.mycompany.cuahangdienthoai.util.Validator;
import java.awt.Component;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Comparator;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableRowSorter;

/**
 * Tiện ích dùng chung cho các {@code JFrame Form}.
 */
public final class UIHelper {

    private UIHelper() {
    }

    public static void configureTable(JTable table) {
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.getTableHeader().setReorderingAllowed(false);
    }

    /**
     * Gắn bộ so sánh theo độ lớn số học cho các cột số trong {@link JTable}.
     */
    public static void setNumericColumnComparators(JTable table, int... columnIndices) {
        if (table.getRowSorter() instanceof TableRowSorter<?> sorter) {
            Comparator<Object> comparator = (o1, o2) -> toBigDecimal(o1).compareTo(toBigDecimal(o2));
            for (int col : columnIndices) {
                sorter.setComparator(col, comparator);
            }
        }
    }

    /**
     * Gắn bộ so sánh theo giá trị tiền tệ cho các cột tiền (định dạng như {@code 10.000.000đ}).
     */
    public static void setMoneyColumnComparators(JTable table, int... columnIndices) {
        if (table.getRowSorter() instanceof TableRowSorter<?> sorter) {
            Comparator<Object> comparator = (o1, o2) -> toMoney(o1).compareTo(toMoney(o2));
            for (int col : columnIndices) {
                sorter.setComparator(col, comparator);
            }
        }
    }

    private static BigDecimal toBigDecimal(Object value) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal bd) {
            return bd;
        }
        if (value instanceof Integer || value instanceof Long || value instanceof Short || value instanceof Byte) {
            return BigDecimal.valueOf(((Number) value).longValue());
        }
        if (value instanceof Number n) {
            return BigDecimal.valueOf(n.doubleValue());
        }
        String text = value.toString().trim();
        if (text.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(text);
    }

    private static BigDecimal toMoney(Object value) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal bd) {
            return bd;
        }
        if (value instanceof Integer || value instanceof Long || value instanceof Short || value instanceof Byte) {
            return BigDecimal.valueOf(((Number) value).longValue());
        }
        if (value instanceof Number n) {
            return BigDecimal.valueOf(n.doubleValue());
        }
        String text = value.toString().trim();
        if (text.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return Validator.requireNonNegativeMoney(text, "Giá trị");
    }

    public static void showInfo(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showWarning(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Cảnh báo", JOptionPane.WARNING_MESSAGE);
    }

    public static boolean confirmDelete(Component parent, String itemDescription) {
        int choice = JOptionPane.showConfirmDialog(
                parent,
                "Bạn có chắc chắn muốn xóa " + itemDescription + " không?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        return choice == JOptionPane.YES_OPTION;
    }

    public static void handleException(Component parent, Exception ex, String actionDescription) {
        if (ex instanceof IllegalArgumentException) {
            showWarning(parent, ex.getMessage());
        } else if (ex instanceof SQLException sqlEx) {
            JOptionPane.showMessageDialog(
                    parent,
                    DBConnection.translateSQLException(sqlEx, actionDescription),
                    "Lỗi cơ sở dữ liệu",
                    JOptionPane.ERROR_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    parent,
                    "Không thể " + actionDescription + ": " + ex.getMessage(),
                    "Lỗi hệ thống",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Chọn mục trong {@link JComboBox} có tiền tố trùng với {@code code} (ví dụ: {@code SP01 - ...}).
     */
    public static void selectComboByCode(JComboBox<String> combo, String code) {
        if (code == null || code.isBlank()) {
            if (combo.getItemCount() > 0) {
                combo.setSelectedIndex(0);
            }
            return;
        }
        String target = code.trim();
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (extractCode(item).equalsIgnoreCase(target)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    public static String extractCode(String comboItem) {
        if (comboItem == null) {
            return "";
        }
        int idx = comboItem.indexOf(" - ");
        return (idx >= 0 ? comboItem.substring(0, idx) : comboItem).trim();
    }

    public static void exportTableWithChooser(Component parent, JTable table, String defaultFileName) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Xuất danh sách ra tệp CSV");
        chooser.setSelectedFile(new File(defaultFileName + ".csv"));
        chooser.setFileFilter(new FileNameExtensionFilter("CSV (UTF-8) (*.csv)", "csv"));

        if (chooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".csv")) {
                file = new File(file.getParentFile(), file.getName() + ".csv");
            }
            try {
                CsvExporter.exportTableToCsv(table.getModel(), file);
                showInfo(parent, "Đã xuất dữ liệu thành công ra tệp:\n" + file.getAbsolutePath());
            } catch (IOException ex) {
                showWarning(parent, "Không thể ghi tệp CSV: " + ex.getMessage());
            }
        }
    }
}
