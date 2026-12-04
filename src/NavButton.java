import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** Пункт меню навигации: иконка, название, подсветка при наведении и цвет активного пункта. */
public class NavButton extends JButton {
    private final String id;
    private final String iconType;
    private boolean active;
    private boolean hover;

    public NavButton(String id, String title, String iconType, String tooltip) {
        super(title);
        this.id = id;
        this.iconType = iconType;
        setFont(Theme.MENU);
        setForeground(Theme.MENU_TEXT);
        setHorizontalAlignment(SwingConstants.LEFT);
        setIconTextGap(14);
        setBorder(new EmptyBorder(11, 16, 11, 16));
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setToolTipText(tooltip);                       // всплывающая подсказка
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        updateIcon();
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
        });
    }

    public String getId() { return id; }
    public boolean isActive() { return active; }

    public void setActive(boolean active) {
        this.active = active;
        setForeground(active ? Color.WHITE : Theme.MENU_TEXT);
        setFont(active ? Theme.MENU.deriveFont(Font.BOLD) : Theme.MENU);
        updateIcon();
        repaint();
    }

    private void updateIcon() {
        setIcon(Icons.create(iconType, 22, active ? Color.WHITE : Theme.MENU_TEXT));
    }

    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (active) {
            g2.setColor(Theme.accent());                // цвет активного пункта
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        } else if (hover) {
            g2.setColor(Theme.SIDEBAR_HOVER);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
