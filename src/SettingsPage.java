import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

/** Страница настроек: цвет оформления, отображение часов и подсказок. */
public class SettingsPage extends PageBase {
    private static final Map<String, Color> COLORS = new LinkedHashMap<>();
    static {
        COLORS.put("Синий", new Color(0x2563EB));
        COLORS.put("Зелёный", new Color(0x16A34A));
        COLORS.put("Фиолетовый", new Color(0x7C3AED));
        COLORS.put("Оранжевый", new Color(0xEA580C));
    }
    private final JComboBox<String> color = new JComboBox<>(COLORS.keySet().toArray(new String[0]));
    private final JCheckBox clock = new JCheckBox("Показывать дату и время в шапке", true);
    private final JCheckBox tips = new JCheckBox("Показывать всплывающие подсказки", true);

    public SettingsPage(AppFrame app) {
        super(app, "Настройки", "Параметры оформления и отображения", true);
        JPanel card = Theme.card();
        card.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(10, 0, 10, 20);
        c.gridx = 0; c.gridy = 0;
        card.add(Theme.label("Цвет оформления", Theme.BODY.deriveFont(Font.BOLD), Theme.TEXT), c);
        c.gridx = 1;
        color.setFont(Theme.BODY);
        color.setToolTipText("Цвет активного пункта меню и кнопок");
        card.add(color, c);
        c.gridx = 0; c.gridy = 1; c.gridwidth = 2;
        clock.setFont(Theme.BODY); clock.setOpaque(false);
        card.add(clock, c);
        c.gridy = 2;
        tips.setFont(Theme.BODY); tips.setOpaque(false);
        card.add(tips, c);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        JButton apply = Theme.button("Применить", true);
        apply.setToolTipText("Сохранить и применить настройки");
        apply.addActionListener(e -> apply());
        JButton reset = Theme.button("Сбросить", false);
        reset.setToolTipText("Вернуть настройки по умолчанию");
        reset.addActionListener(e -> { color.setSelectedIndex(0); clock.setSelected(true); tips.setSelected(true); apply(); });
        buttons.add(apply);
        buttons.add(reset);
        c.gridy = 3; c.insets = new Insets(18, 0, 0, 0);
        card.add(buttons, c);
        c.gridy = 4; c.weighty = 1;
        card.add(Box.createGlue(), c);
        content.add(card, BorderLayout.CENTER);
    }

    private void apply() {
        Theme.setAccent(COLORS.get((String) color.getSelectedItem()));
        ToolTipManager.sharedInstance().setEnabled(tips.isSelected());
        app.setClockVisible(clock.isSelected());
        app.refreshTheme();
        app.setStatus("Настройки применены");
    }
}
