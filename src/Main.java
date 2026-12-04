import javax.swing.*;

/** Точка входа: запускает главное окно SmartNavigation. */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // если не получилось — используется стандартный вид
        }
        SwingUtilities.invokeLater(() -> new AppFrame().setVisible(true));
    }
}
