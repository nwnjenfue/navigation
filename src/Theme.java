import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/** Единый дизайн приложения: цвета, шрифты и вспомогательные методы оформления. */
public final class Theme {
    public static final Color SIDEBAR = new Color(0x1E293B);
    public static final Color SIDEBAR_HOVER = new Color(0x334155);
    public static final Color BACKGROUND = new Color(0xF1F5F9);
    public static final Color CARD = Color.WHITE;
    public static final Color TEXT = new Color(0x0F172A);
    public static final Color MUTED = new Color(0x64748B);
    public static final Color LINE = new Color(0xE2E8F0);
    public static final Color MENU_TEXT = new Color(0xCBD5E1);

    /** Акцентный цвет: им выделяется активный пункт меню и кнопки (меняется в настройках). */
    private static Color accent = new Color(0x2563EB);

    public static final Font TITLE = new Font("SansSerif", Font.BOLD, 26);
    public static final Font HEADING = new Font("SansSerif", Font.BOLD, 18);
    public static final Font BODY = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font SMALL = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font MENU = new Font("SansSerif", Font.PLAIN, 15);

    private Theme() {}

    public static Color accent() { return accent; }
    public static void setAccent(Color c) { accent = c; }

    /** Белая карточка со скруглённой рамкой. */
    public static JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(CARD);
        p.setBorder(new CompoundBorder(new LineBorder(LINE, 1, true), new EmptyBorder(16, 18, 16, 18)));
        return p;
    }

    public static JLabel label(String text, Font font, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setForeground(color);
        return l;
    }

    /** Кнопка в общем стиле: акцентный фон (или светлый для вторичных действий). */
    public static JButton button(String text, boolean primary) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = primary ? accent() : new Color(0xE2E8F0);
                if (getModel().isRollover()) base = primary ? base.darker() : new Color(0xCBD5E1);
                g2.setColor(base);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(primary ? Color.WHITE : TEXT);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(9, 18, 9, 18));
        return b;
    }
}
