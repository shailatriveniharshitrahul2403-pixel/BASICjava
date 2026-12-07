import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class ReproductionLessons {

    // ---------- helper: point at fraction t along a polyline ----------
    static Point2D pointAt(double[][] p, double t) {
        double total = 0;
        for (int i = 0; i < p.length - 1; i++)
            total += Math.hypot(p[i + 1][0] - p[i][0], p[i + 1][1] - p[i][1]);
        double target = t * total, run = 0;
        for (int i = 0; i < p.length - 1; i++) {
            double seg = Math.hypot(p[i + 1][0] - p[i][0], p[i + 1][1] - p[i][1]);
            if (run + seg >= target) {
                double f = (target - run) / seg;
                return new Point2D.Double(p[i][0] + f * (p[i + 1][0] - p[i][0]),
                                          p[i][1] + f * (p[i + 1][1] - p[i][1]));
            }
            run += seg;
        }
        return new Point2D.Double(p[p.length - 1][0], p[p.length - 1][1]);
    }

    static void label(Graphics2D g, int px, int py, int tx, int ty, String text, boolean bold) {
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

    // =====================================================================
    // TAB 1: MALE SYSTEM + SPERM TRANSPORT THROUGH THE DUCTS
    // =====================================================================
    static class MalePanel extends JPanel {
        double time = 0;

        // left-side sperm route: testis -> epididymis -> vas deferens -> urethra
        double[][] left = {{205, 310}, {205, 268}, {190, 215}, {215, 150},
                           {250, 168}, {260, 190}, {260, 400}};
        double[][] right;

        MalePanel() {
            setBackground(Color.WHITE);
            right = new double[left.length][2];
            for (int i = 0; i < left.length; i++) {
                right[i][0] = 520 - left[i][0];   // mirror around x = 260
                right[i][1] = left[i][1];
            }
            new Timer(16, e -> { time += 0.003; repaint(); }).start();
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color tissue = new Color(244, 192, 209);
            Color organ = new Color(237, 147, 177);
            Color line = new Color(153, 53, 86);
            Color duct = new Color(212, 83, 126);

            // bladder
            g.setColor(new Color(181, 212, 244));
            g.fill(new Ellipse2D.Float(215, 75, 90, 70));
            g.setColor(new Color(24, 95, 165));
            g.draw(new Ellipse2D.Float(215, 75, 90, 70));

            // penis (shaft + glans)
            g.setColor(tissue);
            g.fillRoundRect(240, 195, 40, 205, 16, 16);
            g.setColor(organ);
            g.fill(new Ellipse2D.Float(238, 385, 44, 30));
            g.setColor(line);
            g.drawRoundRect(240, 195, 40, 205, 16, 16);
            g.draw(new Ellipse2D.Float(238, 385, 44, 30));

            // testes
            g.setColor(new Color(250, 199, 117));
            g.fill(new Ellipse2D.Float(177, 262, 56, 76));
            g.fill(new Ellipse2D.Float(287, 262, 56, 76));
            g.setColor(new Color(133, 79, 11));
            g.draw(new Ellipse2D.Float(177, 262, 56, 76));
            g.draw(new Ellipse2D.Float(287, 262, 56, 76));

            // prostate
            g.setColor(organ);
            g.fill(new Ellipse2D.Float(232, 155, 56, 36));
            g.setColor(line);
            g.draw(new Ellipse2D.Float(232, 155, 56, 36));

            // vas deferens + epididymis + urethra
            g.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(duct);
            Path2D l = new Path2D.Double();
            l.moveTo(205, 268);
            l.quadTo(180, 200, 215, 150);
            l.quadTo(235, 130, 250, 168);
            g.draw(l);
            Path2D r = new Path2D.Double();
            r.moveTo(315, 268);
            r.quadTo(340, 200, 305, 150);
            r.quadTo(285, 130, 270, 168);
            g.draw(r);
            g.draw(new Arc2D.Float(188, 275, 34, 50, 100, 200, Arc2D.OPEN));
            g.draw(new Arc2D.Float(298, 275, 34, 50, 240, 200, Arc2D.OPEN));
            g.setStroke(new BasicStroke(3f));
            g.setColor(new Color(133, 40, 70));
            g.drawLine(260, 190, 260, 400);
            g.setStroke(new BasicStroke(1f));

            // moving sperm (dots travelling along both routes)
            g.setColor(new Color(12, 68, 124));
            for (int i = 0; i < 8; i++) {
                double t = (time + i / 8.0) % 1.0;
                for (double[][] route : new double[][][]{left, right}) {
                    Point2D p = pointAt(route, t);
                    g.fill(new Ellipse2D.Double(p.getX() - 3, p.getY() - 3, 6, 6));
                }
            }

            // labels
            label(g, 303, 105, 400, 100, "Bladder", false);
            label(g, 332, 200, 400, 165, "Vas deferens", false);
            label(g, 288, 175, 400, 215, "Prostate gland", false);
            label(g, 322, 280, 400, 258, "Epididymis (sperm stored)", false);
            label(g, 343, 310, 400, 305, "Testis (sperm made)", true);
            label(g, 262, 350, 400, 350, "Urethra", false);
            label(g, 280, 395, 400, 395, "Penis", false);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Male Reproductive System: sperm transport", 100, 35);
            g.setFont(new Font("Arial", Font.PLAIN, 13));
            g.drawString("Blue dots = sperm moving from the testes through the ducts", 100, 470);
        }
    }

    // =====================================================================
    // TAB 2: SPERM TRAVEL THROUGH THE FEMALE TRACT TO THE EGG
    // =====================================================================
    static class FemalePanel extends JPanel {
        double time = 0;

        double[][] route = {{260, 420}, {260, 285}, {260, 235}, {270, 190},
                            {308, 168}, {350, 148}, {385, 152}, {398, 180}};

        FemalePanel() {
            setBackground(Color.WHITE);
            new Timer(16, e -> { time += 0.002; repaint(); }).start();
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color pink = new Color(237, 147, 177);
            Color lightPink = new Color(244, 192, 209);
            Color darkPink = new Color(212, 83, 126);
            Color outline = new Color(153, 53, 86);

            g.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(darkPink);
            g.draw(new QuadCurve2D.Float(212, 168, 150, 128, 108, 186));
            g.draw(new QuadCurve2D.Float(308, 168, 370, 128, 412, 186));
            g.setStroke(new BasicStroke(1f));

            g.setColor(new Color(250, 199, 117));
            g.fill(new Ellipse2D.Float(72, 188, 56, 38));
            g.fill(new Ellipse2D.Float(392, 196, 56, 38));
            g.setColor(new Color(133, 79, 11));
            g.draw(new Ellipse2D.Float(72, 188, 56, 38));
            g.draw(new Ellipse2D.Float(392, 196, 56, 38));

            Path2D uterus = new Path2D.Float();
            uterus.moveTo(205, 175);
            uterus.quadTo(260, 125, 315, 175);
            uterus.lineTo(298, 258);
            uterus.lineTo(222, 258);
            uterus.closePath();
            g.setColor(pink);
            g.fill(uterus);
            g.setColor(outline);
            g.draw(uterus);

            g.setColor(darkPink);
            g.fillRoundRect(240, 258, 40, 22, 6, 6);
            g.setColor(lightPink);
            g.fillRoundRect(236, 280, 48, 140, 14, 14);
            g.setColor(outline);
            g.drawRoundRect(236, 280, 48, 140, 14, 14);

            // egg with pulsing ring at the fertilization site
            double pulse = 4 + 3 * Math.sin(time * 40);
            g.setColor(new Color(255, 255, 255, 220));
            g.fill(new Ellipse2D.Double(398 - 11, 180 - 11, 22, 22));
            g.setColor(new Color(186, 117, 23));
            g.setStroke(new BasicStroke(2f));
            g.draw(new Ellipse2D.Double(398 - 11 - pulse / 2, 180 - 11 - pulse / 2, 22 + pulse, 22 + pulse));
            g.setStroke(new BasicStroke(1f));

            // moving sperm
            g.setColor(new Color(12, 68, 124));
            for (int i = 0; i < 14; i++) {
                double t = (time + i * 0.05) % 1.0;
                Point2D p = pointAt(route, t);
                double wiggle = Math.sin(t * 60 + i) * 3;
                g.fill(new Ellipse2D.Double(p.getX() - 3 + wiggle, p.getY() - 3, 6, 6));
            }

            label(g, 365, 152, 480, 76, "Fallopian tube", false);
            label(g, 412, 170, 480, 120, "Egg: fertilization site", true);
            label(g, 448, 215, 480, 200, "Ovary", false);
            label(g, 308, 215, 480, 255, "Uterus", false);
            label(g, 280, 269, 480, 295, "Cervix", false);
            label(g, 284, 350, 480, 355, "Vagina", false);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Sperm travel to the egg (fertilization)", 120, 35);
            g.setFont(new Font("Arial", Font.PLAIN, 13));
            g.drawString("Only a few sperm reach the egg; one sperm fertilizes it.", 120, 470);
        }
    }

    public static void main(String[] args) {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Male system", new MalePanel());
        tabs.addTab("Journey to the egg", new FemalePanel());

        JFrame frame = new JFrame("Reproduction - Biology Presentation");
        frame.add(tabs);
        frame.setSize(700, 560);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}