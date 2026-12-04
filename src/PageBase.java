import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** Общая основа всех страниц: заголовок, подзаголовок, кнопка возврата на главную и область содержимого. */
public abstract class PageBase extends JPanel {
    protected final AppFrame app;
    protected final JPanel content = new JPanel(new BorderLayout());

    protected PageBase(AppFrame app, String title, String subtitle, boolean withBackButton) {
        this.app = app;
        setLayout(new BorderLayout(0, 16));
        setBackground(Theme.BACKGROUND);
        setBorder(new EmptyBorder(24, 28, 24, 28));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JPanel texts = new JPanel();
        texts.setOpaque(false);
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        JLabel t = Theme.label(title, Theme.TITLE, Theme.TEXT);
        JLabel s = Theme.label(subtitle, Theme.BODY, Theme.MUTED);
        t.setAlignmentX(LEFT_ALIGNMENT);
        s.setAlignmentX(LEFT_ALIGNMENT);
        texts.add(t);
        texts.add(Box.createVerticalStrut(4));
        texts.add(s);
        head.add(texts, BorderLayout.CENTER);

        if (withBackButton) {                                  // кнопка возврата на главную страницу
            JButton back = Theme.button("На главную", false);
            back.setIcon(Icons.create("back", 16, Theme.TEXT));
            back.setIconTextGap(8);
            back.setToolTipText("Вернуться на главную страницу");
            back.addActionListener(e -> app.navigate(AppFrame.HOME));
            JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            right.setOpaque(false);
            right.add(back);
            head.add(right, BorderLayout.EAST);
        }
        content.setOpaque(false);
        add(head, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }

    /** Вызывается при каждом открытии страницы (можно обновить данные). */
    public void onShow() {}
}
