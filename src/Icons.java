import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/** Иконки пунктов меню. Рисуются средствами Java2D, поэтому отдельные файлы картинок не нужны. */
public final class Icons {
    private Icons() {}

    public static Icon create(String type, int size, Color color) {
        return new Icon() {
            @Override public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                g2.translate(x, y);
                g2.scale(size / 24.0, size / 24.0);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                draw(g2, type);
                g2.dispose();
            }
            @Override public int getIconWidth() { return size; }
            @Override public int getIconHeight() { return size; }
        };
    }

    private static void draw(Graphics2D g, String type) {
        switch (type) {
            case "home" -> {            // домик
                Path2D p = new Path2D.Double();
                p.moveTo(3, 11); p.lineTo(12, 3); p.lineTo(21, 11);
                g.draw(p);
                g.draw(new RoundRectangle2D.Double(6, 10, 12, 11, 2, 2));
                g.draw(new Line2D.Double(10, 21, 10, 15)); g.draw(new Line2D.Double(14, 21, 14, 15));
            }
            case "info" -> {            // «i» в круге
                g.draw(new Ellipse2D.Double(3, 3, 18, 18));
                g.draw(new Line2D.Double(12, 11, 12, 17));
                g.fill(new Ellipse2D.Double(11, 6.5, 2, 2));
            }
            case "users" -> {           // два человека
                g.draw(new Ellipse2D.Double(5, 4, 7, 7));
                g.draw(new Arc2D.Double(2, 13, 13, 12, 0, 180, Arc2D.OPEN));
                g.draw(new Arc2D.Double(13, 5, 6, 6, 90, -180, Arc2D.OPEN));
                g.draw(new Arc2D.Double(15, 13, 8, 10, 0, 160, Arc2D.OPEN));
            }
            case "gear" -> {            // шестерёнка
                g.draw(new Ellipse2D.Double(8, 8, 8, 8));
                for (int i = 0; i < 8; i++) {
                    double a = Math.PI / 4 * i;
                    g.draw(new Line2D.Double(12 + Math.cos(a) * 6.5, 12 + Math.sin(a) * 6.5, 12 + Math.cos(a) * 9.5, 12 + Math.sin(a) * 9.5));
                }
            }
            case "help" -> {            // знак вопроса
                g.draw(new Ellipse2D.Double(3, 3, 18, 18));
                Path2D p = new Path2D.Double();
                p.moveTo(9.5, 9.5);
                p.curveTo(9.5, 6.5, 14.5, 6.5, 14.5, 9.5);
                p.curveTo(14.5, 11.5, 12, 11.5, 12, 14);
                g.draw(p);
                g.fill(new Ellipse2D.Double(11, 16.3, 2, 2));
            }
            case "exit" -> {            // дверь со стрелкой
                Path2D door = new Path2D.Double();
                door.moveTo(10, 4); door.lineTo(4, 4); door.lineTo(4, 20); door.lineTo(10, 20);
                g.draw(door);
                g.draw(new Line2D.Double(9, 12, 20, 12));
                Path2D arrow = new Path2D.Double();
                arrow.moveTo(16, 8); arrow.lineTo(20, 12); arrow.lineTo(16, 16);
                g.draw(arrow);
            }
            case "back" -> {            // стрелка влево
                g.draw(new Line2D.Double(20, 12, 5, 12));
                Path2D arrow = new Path2D.Double();
                arrow.moveTo(11, 6); arrow.lineTo(5, 12); arrow.lineTo(11, 18);
                g.draw(arrow);
            }
            default -> g.draw(new Rectangle2D.Double(4, 4, 16, 16));
        }
    }
}
