import javax.swing.*;
import java.awt.*;

/** Главная страница: приветствие и быстрые переходы в разделы. */
public class HomePage extends PageBase {
    public HomePage(AppFrame app) {
        super(app, "Добро пожаловать", "SmartNavigation — интерактивная система меню навигации", false);
        build();
    }

    /** Строит плитки быстрых переходов (вызывается заново при смене цвета оформления). */
    private void build() {
        content.removeAll();
        JPanel grid = new JPanel(new GridLayout(2, 2, 16, 16));
        grid.setOpaque(false);
        grid.add(tile("О программе", "Версия, назначение и возможности приложения", "info", AppFrame.ABOUT));
        grid.add(tile("Пользователи", "Список пользователей, поиск, добавление и удаление", "users", AppFrame.USERS));
        grid.add(tile("Настройки", "Цвет оформления и отображение даты и времени", "gear", AppFrame.SETTINGS));
        grid.add(tile("Помощь", "Как пользоваться меню и страницами", "help", AppFrame.HELP));
        content.add(grid, BorderLayout.NORTH);
    }

    private JPanel tile(String title, String text, String icon, String target) {
        JPanel card = Theme.card();
        card.setLayout(new BorderLayout(16, 0));
        card.setPreferredSize(new Dimension(300, 140));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.setToolTipText("Открыть раздел «" + title + "»");
        JLabel ic = new JLabel(Icons.create(icon, 36, Theme.accent()));
        ic.setVerticalAlignment(SwingConstants.TOP);
        card.add(ic, BorderLayout.WEST);
        JPanel t = new JPanel();
        t.setOpaque(false);
        t.setLayout(new BoxLayout(t, BoxLayout.Y_AXIS));
        JLabel h = Theme.label(title, Theme.HEADING, Theme.TEXT);
        JLabel d = Theme.label("<html><body style='width:190px'>" + text + "</body></html>", Theme.BODY, Theme.MUTED);
        h.setAlignmentX(LEFT_ALIGNMENT);
        d.setAlignmentX(LEFT_ALIGNMENT);
        t.add(h);
        t.add(Box.createVerticalStrut(6));
        t.add(d);
        card.add(t, BorderLayout.CENTER);
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { app.navigate(target); }
        });
        return card;
    }

    @Override public void onShow() { build(); content.revalidate(); content.repaint(); }
}
