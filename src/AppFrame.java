import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** Главное окно: левое меню навигации, шапка с датой и временем, область страниц и строка состояния. */
public class AppFrame extends JFrame {
    public static final String HOME = "home", ABOUT = "about", USERS = "users", SETTINGS = "settings", HELP = "help", EXIT = "exit";
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy  HH:mm:ss", Locale.forLanguageTag("ru"));

    private final Map<String, NavButton> menu = new LinkedHashMap<>();
    private final Map<String, PageBase> pages = new LinkedHashMap<>();
    private final Map<String, String> titles = new LinkedHashMap<>();
    private final CardLayout cards = new CardLayout();
    private final JPanel pageArea = new JPanel(cards);
    private final JLabel clock = Theme.label("", Theme.BODY, Theme.MUTED);
    private final JLabel status = Theme.label("Готово", Theme.SMALL, Theme.MUTED);
    private String current = null;

    public AppFrame() {
        super("SmartNavigation — меню навигации");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);          // выход только через подтверждение
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { confirmExit(); }
        });
        setSize(1020, 700);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);
        JPanel right = new JPanel(new BorderLayout());
        right.add(buildHeader(), BorderLayout.NORTH);
        pageArea.setBackground(Theme.BACKGROUND);
        right.add(pageArea, BorderLayout.CENTER);
        right.add(buildStatusBar(), BorderLayout.SOUTH);
        add(right, BorderLayout.CENTER);

        addPage(HOME, "Главная", new HomePage(this));
        addPage(ABOUT, "О программе", new AboutPage(this));
        addPage(USERS, "Пользователи", new UsersPage(this));
        addPage(SETTINGS, "Настройки", new SettingsPage(this));

        Timer timer = new Timer(1000, e -> clock.setText(LocalDateTime.now().format(FORMAT)));
        timer.setInitialDelay(0);
        timer.start();
        navigate(HOME);
    }

    // ----------------------------------------------------------------- построение интерфейса
    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(Theme.SIDEBAR);
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(22, 14, 18, 14));
        side.setPreferredSize(new Dimension(250, 0));

        JLabel logo = Theme.label("SmartNavigation", new Font("SansSerif", Font.BOLD, 20), Color.WHITE);
        JLabel sub = Theme.label("Меню навигации", Theme.SMALL, Theme.MENU_TEXT);
        logo.setAlignmentX(LEFT_ALIGNMENT);
        sub.setAlignmentX(LEFT_ALIGNMENT);
        side.add(logo);
        side.add(Box.createVerticalStrut(2));
        side.add(sub);
        side.add(Box.createVerticalStrut(24));

        addMenuItem(side, HOME, "Главная", "home", "Перейти на главную страницу");
        addMenuItem(side, ABOUT, "О программе", "info", "Сведения о приложении");
        addMenuItem(side, USERS, "Пользователи", "users", "Список пользователей системы");
        addMenuItem(side, SETTINGS, "Настройки", "gear", "Цвет оформления и параметры отображения");
        addMenuItem(side, HELP, "Помощь", "help", "Открыть окно справки");
        side.add(Box.createVerticalGlue());
        addMenuItem(side, EXIT, "Выход", "exit", "Закрыть приложение");
        return side;
    }

    private void addMenuItem(JPanel side, String id, String title, String icon, String tip) {
        NavButton b = new NavButton(id, title, icon, tip);
        b.addActionListener(e -> navigate(id));
        menu.put(id, b);
        titles.put(id, title);
        side.add(b);
        side.add(Box.createVerticalStrut(4));
    }

    private JPanel buildHeader() {
        JPanel head = new JPanel(new BorderLayout());
        head.setBackground(Color.WHITE);
        head.setBorder(new javax.swing.border.CompoundBorder(
            new javax.swing.border.MatteBorder(0, 0, 1, 0, Theme.LINE), new EmptyBorder(14, 28, 14, 28)));
        head.add(Theme.label("Информационная система", Theme.HEADING, Theme.TEXT), BorderLayout.WEST);
        clock.setToolTipText("Текущая дата и время");
        head.add(clock, BorderLayout.EAST);
        return head;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Color.WHITE);
        bar.setBorder(new javax.swing.border.CompoundBorder(
            new javax.swing.border.MatteBorder(1, 0, 0, 0, Theme.LINE), new EmptyBorder(6, 28, 6, 28)));
        bar.add(status, BorderLayout.WEST);
        return bar;
    }

    private void addPage(String id, String title, PageBase page) {
        pages.put(id, page);
        pageArea.add(page, id);
    }

    // ----------------------------------------------------------------- навигация
    /** Проверка выбранного пункта: допустимый ли идентификатор. */
    private boolean isValidItem(String id) {
        return id != null && menu.containsKey(id);
    }

    /** Единая точка перехода: проверяет пункт меню и выполняет действие (страница, справка, выход). */
    public void navigate(String id) {
        if (!isValidItem(id)) {
            setStatus("Неизвестный пункт меню: " + id);
            return;
        }
        switch (id) {
            case HELP -> showHelp();
            case EXIT -> confirmExit();
            default -> {
                if (id.equals(current)) {
                    setStatus("Раздел «" + titles.get(id) + "» уже открыт");
                    return;
                }
                current = id;
                cards.show(pageArea, id);
                pages.get(id).onShow();
                highlight(id);
                setStatus("Открыт раздел: " + titles.get(id));
            }
        }
    }

    private void highlight(String activeId) {
        menu.forEach((key, b) -> b.setActive(key.equals(activeId)));
    }

    public void showHelp() {
        highlight(HELP);                                           // на время показа справки пункт подсвечен
        String text = "<html><body style='width:430px'><b>Как пользоваться программой</b><br><br>"
            + "• Меню слева переключает разделы: Главная, О программе, Пользователи, Настройки.<br>"
            + "• Активный раздел подсвечивается цветом.<br>"
            + "• Кнопка «На главную» на каждой странице возвращает на главную страницу.<br>"
            + "• В разделе «Пользователи» можно искать, добавлять и удалять пользователей.<br>"
            + "• В разделе «Настройки» меняются цвет оформления и показ даты и времени.<br>"
            + "• Пункт «Выход» закрывает программу после подтверждения.</body></html>";
        JOptionPane.showMessageDialog(this, text, "Помощь", JOptionPane.INFORMATION_MESSAGE);
        highlight(current);
        setStatus("Справка закрыта");
    }

    /** Подтверждение выхода из приложения. */
    public void confirmExit() {
        Object[] options = {"Да, выйти", "Остаться"};
        int res = JOptionPane.showOptionDialog(this, "Вы действительно хотите выйти из приложения?", "Подтверждение выхода",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
        if (res == 0) {
            dispose();
            System.exit(0);
        }
        setStatus("Выход отменён");
    }

    // ----------------------------------------------------------------- вспомогательное
    public void setStatus(String text) { status.setText(text); }
    public void setClockVisible(boolean visible) { clock.setVisible(visible); }
    public String currentPage() { return current; }

    /** Применяет новый акцентный цвет ко всему окну. */
    public void refreshTheme() {
        menu.values().forEach(b -> b.setActive(b.isActive()));
        pages.get(HOME).onShow();
        SwingUtilities.updateComponentTreeUI(this);
        repaint();
    }
}
