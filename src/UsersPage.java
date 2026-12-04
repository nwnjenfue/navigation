import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.util.regex.Pattern;

/** Страница со списком пользователей: таблица, поиск, добавление и удаление. */
public class UsersPage extends PageBase {
    private static final Pattern EMAIL = Pattern.compile("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+");
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Имя", "Email", "Роль", "Статус"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
    private final JLabel count = Theme.label("", Theme.SMALL, Theme.MUTED);
    private int nextId = 1;

    public UsersPage(AppFrame app) {
        super(app, "Пользователи", "Список пользователей системы", true);
        addUser("Айдар Сейтов", "aidar@mail.kz", "Администратор", "Активен");
        addUser("Мадина Ким", "madina@mail.kz", "Редактор", "Активен");
        addUser("Данияр Ахметов", "daniyar@mail.kz", "Пользователь", "Активен");
        addUser("Алия Нурланова", "aliya@mail.kz", "Пользователь", "Заблокирован");
        addUser("Ерлан Омаров", "erlan@mail.kz", "Редактор", "Активен");
        addUser("Зарина Бекова", "zarina@mail.kz", "Пользователь", "Активен");

        JPanel tools = new JPanel(new BorderLayout(10, 0));
        tools.setOpaque(false);
        JTextField search = new JTextField();
        search.setFont(Theme.BODY);
        search.setToolTipText("Введите часть имени или email");
        search.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.LINE), new EmptyBorder(8, 10, 8, 10)));
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            void apply() {
                String q = search.getText().trim();
                sorter.setRowFilter(q.isEmpty() ? null : RowFilter.regexFilter("(?iu)" + Pattern.quote(q), 1, 2));
                updateCount();
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { apply(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { apply(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { apply(); }
        });
        JPanel left = new JPanel(new BorderLayout(8, 0));
        left.setOpaque(false);
        left.add(Theme.label("Поиск:", Theme.BODY, Theme.MUTED), BorderLayout.WEST);
        left.add(search, BorderLayout.CENTER);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        JButton add = Theme.button("Добавить пользователя", true);
        add.setToolTipText("Открыть форму нового пользователя");
        add.addActionListener(e -> showAddDialog());
        JButton del = Theme.button("Удалить выбранного", false);
        del.setToolTipText("Удалить выделенную строку таблицы");
        del.addActionListener(e -> deleteSelected());
        buttons.add(add);
        buttons.add(del);
        tools.add(left, BorderLayout.CENTER);
        tools.add(buttons, BorderLayout.EAST);

        table.setRowSorter(sorter);
        table.setFont(Theme.BODY);
        table.setRowHeight(34);
        table.setShowVerticalLines(false);
        table.setGridColor(Theme.LINE);
        table.setSelectionBackground(new Color(0xDBEAFE));
        table.setSelectionForeground(Theme.TEXT);
        table.getTableHeader().setFont(Theme.BODY.deriveFont(Font.BOLD));
        table.getTableHeader().setBackground(new Color(0xF8FAFC));
        table.getColumnModel().getColumn(0).setMaxWidth(60);
        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
                super.getTableCellRendererComponent(t, v, s, f, r, c);
                if (!s) setForeground("Активен".equals(v) ? new Color(0x15803D) : new Color(0xB91C1C));
                return this;
            }
        });
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(Theme.LINE));
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel box = new JPanel(new BorderLayout(0, 10));
        box.setOpaque(false);
        box.add(tools, BorderLayout.NORTH);
        box.add(scroll, BorderLayout.CENTER);
        box.add(count, BorderLayout.SOUTH);
        content.add(box, BorderLayout.CENTER);
        updateCount();
    }

    private void addUser(String name, String email, String role, String status) {
        model.addRow(new Object[]{nextId++, name, email, role, status});
    }

    private void updateCount() {
        count.setText("Показано пользователей: " + table.getRowCount() + " из " + model.getRowCount());
    }

    private void showAddDialog() {
        JTextField name = new JTextField(22), email = new JTextField(22);
        JComboBox<String> role = new JComboBox<>(new String[]{"Пользователь", "Редактор", "Администратор"});
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Имя:")); form.add(name);
        form.add(new JLabel("Email:")); form.add(email);
        form.add(new JLabel("Роль:")); form.add(role);
        while (true) {
            int res = JOptionPane.showConfirmDialog(app, form, "Новый пользователь", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (res != JOptionPane.OK_OPTION) return;
            if (name.getText().trim().length() < 2) { error("Укажите имя пользователя."); continue; }
            if (!EMAIL.matcher(email.getText().trim()).matches()) { error("Адрес электронной почты указан неверно."); continue; }
            addUser(name.getText().trim(), email.getText().trim(), (String) role.getSelectedItem(), "Активен");
            updateCount();
            app.setStatus("Добавлен пользователь: " + name.getText().trim());
            return;
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(app, "Сначала выберите пользователя в таблице.", "Удаление", JOptionPane.INFORMATION_MESSAGE); return; }
        int mr = table.convertRowIndexToModel(row);
        String name = String.valueOf(model.getValueAt(mr, 1));
        int res = JOptionPane.showConfirmDialog(app, "Удалить пользователя «" + name + "»?", "Подтверждение", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (res == JOptionPane.YES_OPTION) {
            model.removeRow(mr);
            updateCount();
            app.setStatus("Удалён пользователь: " + name);
        }
    }

    private void error(String text) { JOptionPane.showMessageDialog(app, text, "Ошибка", JOptionPane.ERROR_MESSAGE); }
}
