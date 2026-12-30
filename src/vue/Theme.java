package vue;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 * Thème graphique Vert et Blanc pour l'application.
 */
public class Theme {

    public static final Color GREEN_DARK   = new Color(27, 94, 32);
    public static final Color GREEN_MAIN   = new Color(46, 125, 50);
    public static final Color GREEN_LIGHT  = new Color(232, 245, 233);
    public static final Color WHITE        = Color.WHITE;
    public static final Color TEXT_DARK    = new Color(33, 33, 33);
    public static final Color BORDER_GREEN = new Color(165, 214, 167);

    public static void applyGlobalTheme() {
        UIManager.put("Panel.background", WHITE);
        UIManager.put("OptionPane.background", WHITE);
        UIManager.put("OptionPane.messageForeground", TEXT_DARK);
        UIManager.put("Label.foreground", GREEN_DARK);
        UIManager.put("TextField.background", WHITE);
        UIManager.put("TextField.foreground", TEXT_DARK);
        UIManager.put("TextField.caretForeground", GREEN_DARK);
        UIManager.put("ComboBox.background", WHITE);
        UIManager.put("ComboBox.foreground", TEXT_DARK);
        UIManager.put("ComboBox.selectionBackground", GREEN_LIGHT);
        UIManager.put("ComboBox.selectionForeground", GREEN_DARK);
        UIManager.put("Table.background", WHITE);
        UIManager.put("Table.foreground", TEXT_DARK);
        UIManager.put("Table.gridColor", BORDER_GREEN);
        UIManager.put("Table.selectionBackground", GREEN_LIGHT);
        UIManager.put("Table.selectionForeground", GREEN_DARK);
        UIManager.put("TabbedPane.background", GREEN_LIGHT);
        UIManager.put("TabbedPane.foreground", GREEN_DARK);
        UIManager.put("TabbedPane.selected", GREEN_MAIN);
    }

    public static void styleButton(JButton btn) {
        btn.setBackground(GREEN_MAIN);
        btn.setForeground(WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(new EmptyBorder(6, 14, 6, 14));
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleSecondaryButton(JButton btn) {
        btn.setBackground(GREEN_LIGHT);
        btn.setForeground(GREEN_DARK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GREEN_MAIN, 1, true),
                new EmptyBorder(5, 13, 5, 13)));
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleTable(JTable table) {
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(BORDER_GREEN);
        table.setSelectionBackground(GREEN_LIGHT);
        table.setSelectionForeground(GREEN_DARK);
        table.setBackground(WHITE);
        table.setForeground(TEXT_DARK);

        JTableHeader header = table.getTableHeader();
        header.setBackground(GREEN_DARK);
        header.setForeground(WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getWidth(), 32));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }
    }

    public static void styleForm(Component c) {
        if (c instanceof JPanel) {
            c.setBackground(WHITE);
            for (Component child : ((JPanel) c).getComponents()) {
                styleForm(child);
            }
        } else if (c instanceof JLabel) {
            c.setForeground(GREEN_DARK);
            c.setFont(new Font("Segoe UI", Font.BOLD, 13));
        } else if (c instanceof JTextField) {
            JTextField tf = (JTextField) c;
            tf.setBackground(WHITE);
            tf.setForeground(TEXT_DARK);
            tf.setCaretColor(GREEN_DARK);
            tf.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(GREEN_MAIN, 1, true),
                    new EmptyBorder(4, 6, 4, 6)));
        } else if (c instanceof JComboBox) {
            JComboBox<?> cb = (JComboBox<?>) c;
            cb.setBackground(WHITE);
            cb.setForeground(TEXT_DARK);
            cb.setBorder(new LineBorder(GREEN_MAIN, 1, true));
        }
    }
}