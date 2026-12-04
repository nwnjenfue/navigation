import javax.swing.*;
import java.awt.*;

/** Страница «О программе». */
public class AboutPage extends PageBase {
    public AboutPage(AppFrame app) {
        super(app, "О программе", "Сведения о приложении", true);
        JPanel card = Theme.card();
        card.setLayout(new GridBagLayout());
        String[][] rows = {
            {"Название", "SmartNavigation"},
            {"Версия", "1.0"},
            {"Назначение", "Интерактивное меню навигации: переходы между разделами, окна с информацией, управление пользователями"},
            {"Технологии", "Java 17+, библиотека Swing"},
            {"Автор", "Термезбек Абильмансур"},
        };
        GridBagConstraints c = new GridBagConstraints();
        c.anchor = GridBagConstraints.NORTHWEST;
        c.insets = new Insets(8, 0, 8, 24);
        for (int i = 0; i < rows.length; i++) {
            c.gridy = i;
            c.gridx = 0;
            c.weightx = 0;
            card.add(Theme.label(rows[i][0], Theme.BODY.deriveFont(Font.BOLD), Theme.MUTED), c);
            c.gridx = 1;
            c.weightx = 1;
            card.add(Theme.label("<html><body style='width:440px'>" + rows[i][1] + "</body></html>", Theme.BODY, Theme.TEXT), c);
        }
        c.gridy = rows.length;
        c.gridx = 0;
        c.gridwidth = 2;
        c.weighty = 1;
        card.add(Box.createGlue(), c);
        content.add(card, BorderLayout.CENTER);
    }
}
