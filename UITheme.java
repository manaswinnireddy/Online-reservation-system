package com.railway.util;

import javax.swing.text.JTextComponent;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UITheme {

    public static boolean darkMode = true;

    public static final Color DARK_BG          = new Color(15,  20,  35);
    public static final Color DARK_SURFACE     = new Color(24,  32,  50);
    public static final Color DARK_CARD        = new Color(32,  42,  65);
    public static final Color DARK_ACCENT      = new Color(59, 130, 246);   // blue-500
    public static final Color DARK_ACCENT2     = new Color(16, 185, 129);   // emerald
    public static final Color DARK_DANGER      = new Color(239, 68, 68);
    public static final Color DARK_WARNING     = new Color(245,158, 11);
    public static final Color DARK_TEXT        = new Color(226,232,240);
    public static final Color DARK_SUBTEXT     = new Color(148,163,184);
    public static final Color DARK_BORDER      = new Color(51, 65, 85);
    public static final Color DARK_INPUT_BG    = new Color(15, 23, 42);
    public static final Color DARK_HOVER       = new Color(45, 58, 85);

    public static final Color LIGHT_BG         = new Color(248,250,252);
    public static final Color LIGHT_SURFACE    = new Color(255,255,255);
    public static final Color LIGHT_CARD       = new Color(241,245,249);
    public static final Color LIGHT_ACCENT     = new Color(37, 99, 235);
    public static final Color LIGHT_ACCENT2    = new Color(5, 150,105);
    public static final Color LIGHT_DANGER     = new Color(220, 38, 38);
    public static final Color LIGHT_WARNING    = new Color(217,119, 6);
    public static final Color LIGHT_TEXT       = new Color(15, 23, 42);
    public static final Color LIGHT_SUBTEXT    = new Color(100,116,139);
    public static final Color LIGHT_BORDER     = new Color(203,213,225);
    public static final Color LIGHT_INPUT_BG   = new Color(255,255,255);
    public static final Color LIGHT_HOVER      = new Color(226,232,240);

    public static final Font FONT_TITLE    = new Font("Segoe UI", Font.BOLD,  28);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD,  18);
    public static final Font FONT_HEADING  = new Font("Segoe UI", Font.BOLD,  14);
    public static final Font FONT_BODY     = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL    = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_MONO     = new Font("Consolas",  Font.PLAIN, 13);
    public static final Font FONT_BUTTON   = new Font("Segoe UI", Font.BOLD,  13);

    public static Color bg()        { return darkMode ? DARK_BG        : LIGHT_BG;       }
    public static Color surface()   { return darkMode ? DARK_SURFACE   : LIGHT_SURFACE;  }
    public static Color card()      { return darkMode ? DARK_CARD      : LIGHT_CARD;     }
    public static Color accent()    { return darkMode ? DARK_ACCENT    : LIGHT_ACCENT;   }
    public static Color accent2()   { return darkMode ? DARK_ACCENT2   : LIGHT_ACCENT2;  }
    public static Color danger()    { return darkMode ? DARK_DANGER    : LIGHT_DANGER;   }
    public static Color warning()   { return darkMode ? DARK_WARNING   : LIGHT_WARNING;  }
    public static Color text()      { return darkMode ? DARK_TEXT      : LIGHT_TEXT;     }
    public static Color subtext()   { return darkMode ? DARK_SUBTEXT   : LIGHT_SUBTEXT;  }
    public static Color border()    { return darkMode ? DARK_BORDER    : LIGHT_BORDER;   }
    public static Color inputBg()   { return darkMode ? DARK_INPUT_BG  : LIGHT_INPUT_BG; }
    public static Color hover()     { return darkMode ? DARK_HOVER     : LIGHT_HOVER;    }

    public static JButton primaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(accent());
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(accent().brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(accent());
            }
        });
        return btn;
    }

    public static JButton dangerButton(String text) {
        JButton btn = primaryButton(text);
        btn.setBackground(danger());
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(danger().brighter()); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(danger()); }
        });
        return btn;
    }

    public static JButton secondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(surface());
        btn.setForeground(accent());
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accent(), 1),
                new EmptyBorder(9, 20, 9, 20)));
        return btn;
    }

    public static JTextField styledField(int cols) {
        JTextField field = new JTextField(cols);
        styleInput(field);
        return field;
    }

    public static JPasswordField styledPasswordField(int cols) {
        JPasswordField field = new JPasswordField(cols);
        styleInput(field);
        return field;
    }

    private static void styleInput(JTextComponent c) {
        c.setFont(FONT_BODY);
        c.setBackground(inputBg());
        c.setForeground(text());
        c.setCaretColor(text());
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border(), 1),
                new EmptyBorder(8, 12, 8, 12)));
    }

    public static JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_BODY);
        lbl.setForeground(subtext());
        return lbl;
    }

    public static JLabel heading(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_SUBTITLE);
        lbl.setForeground(UITheme.text());
        return lbl;
    }

    public static JPanel cardPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(card());
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border(), 1),
                new EmptyBorder(16, 18, 16, 18)));
        return p;
    }

    public static <T> JComboBox<T> styledCombo(T[] items) {
        JComboBox<T> combo = new JComboBox<>(items);
        combo.setFont(FONT_BODY);
        combo.setBackground(inputBg());
        combo.setForeground(text());
        return combo;
    }

    public static void applyGlobalDefaults() {
        UIManager.put("Panel.background",          bg());
        UIManager.put("Label.foreground",          text());
        UIManager.put("TextField.background",      inputBg());
        UIManager.put("TextField.foreground",      text());
        UIManager.put("TextField.caretForeground", text());
        UIManager.put("PasswordField.background",  inputBg());
        UIManager.put("PasswordField.foreground",  text());
        UIManager.put("ComboBox.background",       inputBg());
        UIManager.put("ComboBox.foreground",       text());
        UIManager.put("Table.background",          surface());
        UIManager.put("Table.foreground",          text());
        UIManager.put("Table.gridColor",           border());
        UIManager.put("TableHeader.background",    card());
        UIManager.put("TableHeader.foreground",    accent());
        UIManager.put("ScrollPane.background",     bg());
        UIManager.put("Viewport.background",       surface());
        UIManager.put("OptionPane.background",     surface());
        UIManager.put("OptionPane.messageForeground", text());
    }
}