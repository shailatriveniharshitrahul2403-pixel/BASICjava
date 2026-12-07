import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class MenstrualCycle extends JPanel {

    double day = 0;   // 0 to 28

    public MenstrualCycle() {
        setBackground(Color.WHITE);
        new Timer(16, e -> { day = (day + 0.02) % 28; repaint(); }).start();
    }

    // ---------- model ----------
    static double lining(double d) {          // thickness 0..1
        if (d < 5)  return 0.85 - 0.75 * (d / 5);
        if (d < 14) return 0.10 + 0.45 * (d - 5) / 9;
        if (d < 24) return 0.55 + 0.40 * (d - 14) / 10;
        return 0.95 - 0.10 * (d - 24) / 4;
    }

    static double estrogen(double d) {
        double v = 0.15 + 0.85 * Math.exp(-Math.pow(d - 13, 2) / 8)
                        + 0.40 * Math.exp(-Math.pow(d - 21, 2) / 18);
        return Math.min(v, 1.0);
    }

    static double progesterone(double d) {
        if (d < 14) return 0.05;
        return 0.05 + 0.95 * Math.exp(-Math.pow(d - 21, 2) / 32);
    }

    // ---------- helpers ----------
    void label(Graphics2D g, int px, int py, int tx, int ty, String text, boolean bold) {
        g.setColor(Color.GRAY);
        g.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                10f, new float[]{4f, 3f}, 0f));
        g.drawLine(px, py, tx - 6, ty - 4);
        g.setStroke(new BasicStroke(1f));
        g.fillOval(px - 2, py - 2, 5, 5);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", bold ? Font.BOLD : Font.PLAIN, 14));
        g.drawString(text, tx, ty);
    }

    // x and y of a day / value on the hormone graph
    static final int GX0 = 60, GX1 = 660, GY0 = 420, GY1 = 550;
    static double gx(double d) { return GX0 + d / 28.0 * (GX1 - GX0); }
    static double gy(double v) { return GY1 - v * (GY1 - GY0 - 10); }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color pink = new Color(237, 147, 177);
        Color darkPink = new Color(212, 83, 126);
        Color outline = new Color(153, 53, 86);
        double d = day;
        double thick = lining(d);

        // ----- fallopian tubes -----
        g.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(darkPink);
        g.draw(new QuadCurve2D.Float(212, 168, 150, 128, 108, 186));
        g.draw(new QuadCurve2D.Float(308, 168, 370, 128, 412, 186));
        g.setStroke(new BasicStroke(1f));

        // ----- ovaries -----
        g.setColor(new Color(250, 199, 117));
        g.fill(new Ellipse2D.Float(72, 188, 56, 38));
        g.fill(new Ellipse2D.Float(392, 188, 56, 38));
        g.setColor(new Color(133, 79, 11));
        g.draw(new Ellipse2D.Float(72, 188, 56, 38));
        g.draw(new Ellipse2D.Float(392, 188, 56, 38));

        // ----- follicle / corpus luteum in the right ovary -----
        double fx = 418, fy = 207;
        if (d < 14) {
            double r = d < 5 ? 3 : 3 + 9 * (d - 5) / 9;
            g.setColor(new Color(255, 250, 235));
            g.fill(new Ellipse2D.Double(fx - r, fy - r, 2 * r, 2 * r));
            g.setColor(new Color(186, 117, 23));
            g.draw(new Ellipse2D.Double(fx - r, fy - r, 2 * r, 2 * r));
            g.fill(new Ellipse2D.Double(fx - 2, fy - 2, 4, 4));      // the egg inside
        } else {
            double r = d < 24 ? 8 + 2 * (d - 14) / 10 : 10 - 6 * (d - 24) / 4;
            g.setColor(new Color(239, 159, 39));
            g.fill(new Ellipse2D.Double(fx - r, fy - r, 2 * r, 2 * r));
            g.setColor(new Color(133, 79, 11));
            g.draw(new Ellipse2D.Double(fx - r, fy - r, 2 * r, 2 * r));
        }

        // ----- released egg travelling along the right tube -----
        if (d >= 14 && d < 18) {
            double u = (d - 14) / 4.0, s = 1 - u;
            double ex = s * s * 308 + 2 * s * u * 370 + u * u * 412;
            double ey = s * s * 168 + 2 * s * u * 128 + u * u * 186;
            // note: s runs 1 -> 0, so start near the ovary end (412,186)
            ex = u * u * 308 + 2 * s * u * 370 + s * s * 412;
            ey = u * u * 168 + 2 * s * u * 128 + s * s * 186;
            g.setColor(Color.WHITE);
            g.fill(new Ellipse2D.Double(ex - 5, ey - 5, 10, 10));
            g.setColor(new Color(186, 117, 23));
            g.draw(new Ellipse2D.Double(ex - 5, ey - 5, 10, 10));
        }

        // ----- uterus wall -----
        Path2D uterus = new Path2D.Float();
        uterus.moveTo(205, 175); uterus.quadTo(260, 125, 315, 175);
        uterus.lineTo(298, 258); uterus.lineTo(222, 258); uterus.closePath();
        g.setColor(pink); g.fill(uterus);
        g.setColor(outline); g.draw(uterus);

        // ----- lining (dark) with lumen (light) shrinking as lining thickens -----
        Path2D cavity = new Path2D.Float();
        cavity.moveTo(232, 176); cavity.quadTo(260, 152, 288, 176);
        cavity.lineTo(274, 246); cavity.lineTo(246, 246); cavity.closePath();
        g.setColor(d < 5 ? new Color(200, 50, 60) : new Color(176, 40, 85));
        g.fill(cavity);

        AffineTransform at = new AffineTransform();
        at.translate(260, 205);
        at.scale(1 - 0.80 * thick, 1 - 0.35 * thick);
        at.translate(-260, -205);
        g.setColor(new Color(251, 234, 240));
        g.fill(cavity.createTransformedShape(at));

        // ----- cervix + vagina -----
        g.setColor(darkPink);
        g.fillRoundRect(240, 258, 40, 22, 6, 6);
        g.setColor(new Color(244, 192, 209));
        g.fillRoundRect(236, 280, 48, 70, 14, 14);

        // ----- menstrual flow during days 1-5 -----
        if (d < 5) {
            g.setColor(new Color(190, 30, 45));
            for (int i = 0; i < 6; i++) {
                double y = 286 + ((d * 40 + i * 11) % 56);
                double x = 248 + (i % 3) * 10;
                g.fill(new Ellipse2D.Double(x, y, 5, 5));
            }
        }

        // ----- labels -----
        label(g, 365, 152, 480, 76, "Fallopian tube", false);
        label(g, 440, 200, 480, 125, "Ovary (follicle / corpus luteum)", false);
        label(g, 285, 200, 480, 200, "Uterine lining (endometrium)", true);
        label(g, 280, 269, 480, 276, "Cervix", false);
        label(g, 284, 320, 480, 330, "Vagina", false);

        // ----- title + phase caption -----
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("The menstrual cycle (28-day example)", 150, 30);

        String phase;
        if (d < 5)         phase = "Menstruation (days 1-5): the uterine lining is shed. Hormone levels are low.";
        else if (d < 13.5) phase = "Follicular phase (days 6-13): a follicle matures; estrogen rebuilds the lining.";
        else if (d < 15.5) phase = "Ovulation (about day 14): an LH surge releases the egg from the ovary.";
        else               phase = "Luteal phase (days 15-28): corpus luteum makes progesterone; if no pregnancy, it falls.";
        g.setFont(new Font("Arial", Font.PLAIN, 13));
        g.drawString(phase, 40, 395);

        // ================= hormone graph =================
        // phase bands
        g.setColor(new Color(255, 200, 200, 90));
        g.fill(new Rectangle2D.Double(gx(0), GY0, gx(5) - gx(0), GY1 - GY0));
        g.setColor(new Color(200, 225, 250, 90));
        g.fill(new Rectangle2D.Double(gx(5), GY0, gx(14) - gx(5), GY1 - GY0));
        g.setColor(new Color(255, 235, 190, 90));
        g.fill(new Rectangle2D.Double(gx(14), GY0, gx(28) - gx(14), GY1 - GY0));

        // axes
        g.setColor(Color.DARK_GRAY);
        g.drawLine(GX0, GY0, GX0, GY1);
        g.drawLine(GX0, GY1, GX1, GY1);

        // ovulation line
        g.setColor(Color.GRAY);
        g.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                10f, new float[]{4f, 3f}, 0f));
        g.drawLine((int) gx(14), GY0, (int) gx(14), GY1);
        g.setStroke(new BasicStroke(1f));

        // curves
        g.setStroke(new BasicStroke(2.5f));
        Path2D est = new Path2D.Double(), pro = new Path2D.Double();
        for (double x = 0; x <= 28; x += 0.25) {
            if (x == 0) { est.moveTo(gx(x), gy(estrogen(x))); pro.moveTo(gx(x), gy(progesterone(x))); }
            else        { est.lineTo(gx(x), gy(estrogen(x))); pro.lineTo(gx(x), gy(progesterone(x))); }
        }
        g.setColor(new Color(24, 95, 165)); g.draw(est);
        g.setColor(new Color(163, 45, 45)); g.draw(pro);
        g.setStroke(new BasicStroke(1f));

        // moving day marker
        g.setColor(Color.BLACK);
        g.drawLine((int) gx(d), GY0, (int) gx(d), GY1);
        g.fill(new Ellipse2D.Double(gx(d) - 4, gy(estrogen(d)) - 4, 8, 8));
        g.fill(new Ellipse2D.Double(gx(d) - 4, gy(progesterone(d)) - 4, 8, 8));

        // graph labels
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.setColor(new Color(24, 95, 165));  g.drawString("Estrogen", 480, 438);
        g.setColor(new Color(163, 45, 45));  g.drawString("Progesterone", 560, 438);
        g.setColor(Color.DARK_GRAY);
        g.drawString("Menstruation", (int) gx(0) + 2, GY1 + 16);
        g.drawString("Follicular phase", (int) gx(7.5) - 40, GY1 + 16);
        g.drawString("Luteal phase", (int) gx(21) - 30, GY1 + 16);
        g.drawString("Ovulation", (int) gx(14) + 4, GY0 + 12);
        g.drawString("Hormone level", 4, GY0 + 5);
        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.setColor(Color.BLACK);
        g.drawString("Day " + ((int) d + 1), (int) gx(d) + 6, GY1 - 8);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Menstrual Cycle - Biology Presentation");
        frame.add(new MenstrualCycle());
        frame.setSize(720, 640);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}