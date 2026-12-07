import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class FertilizationImplantation extends JPanel {

    double p = 0;   // progress through the whole sequence, 0 to 1

    // path from the ovary end of the tube into the uterus
    double[][] route = {{398, 180}, {385, 152}, {350, 148}, {308, 168}, {275, 190}, {262, 205}};
    double[] wall = {292, 210};   // implantation site on the uterine lining

    public FertilizationImplantation() {
        setBackground(Color.WHITE);
        new Timer(16, e -> { p = (p + 0.0007) % 1.0; repaint(); }).start();
    }

    static Point2D pointAt(double[][] pts, double t) {
        double total = 0;
        for (int i = 0; i < pts.length - 1; i++)
            total += Math.hypot(pts[i + 1][0] - pts[i][0], pts[i + 1][1] - pts[i][1]);
        double target = t * total, run = 0;
        for (int i = 0; i < pts.length - 1; i++) {
            double seg = Math.hypot(pts[i + 1][0] - pts[i][0], pts[i + 1][1] - pts[i][1]);
            if (run + seg >= target) {
                double f = (target - run) / seg;
                return new Point2D.Double(pts[i][0] + f * (pts[i + 1][0] - pts[i][0]),
                                          pts[i][1] + f * (pts[i + 1][1] - pts[i][1]));
            }
            run += seg;
        }
        return new Point2D.Double(pts[pts.length - 1][0], pts[pts.length - 1][1]);
    }

    void cell(Graphics2D g, double x, double y, double r) {
        g.setColor(new Color(255, 245, 225));
        g.fill(new Ellipse2D.Double(x - r, y - r, 2 * r, 2 * r));
        g.setColor(new Color(186, 117, 23));
        g.draw(new Ellipse2D.Double(x - r, y - r, 2 * r, 2 * r));
    }

    // stage: 0 zygote, 1 two cells, 2 four cells, 3 morula, 4 blastocyst
    void embryo(Graphics2D g, double cx, double cy, int stage) {
        g.setStroke(new BasicStroke(1f));
        if (stage <= 3) {
            g.setColor(new Color(186, 117, 23, 120));
            g.draw(new Ellipse2D.Double(cx - 17, cy - 17, 34, 34));   // zona pellucida
        }
        switch (stage) {
            case 0: cell(g, cx, cy, 11); break;
            case 1: cell(g, cx - 7, cy, 8); cell(g, cx + 7, cy, 8); break;
            case 2:
                cell(g, cx - 7, cy - 7, 7); cell(g, cx + 7, cy - 7, 7);
                cell(g, cx - 7, cy + 7, 7); cell(g, cx + 7, cy + 7, 7);
                break;
            case 3:
                for (int i = 0; i < 8; i++) {
                    double a = i * Math.PI / 4;
                    cell(g, cx + 11 * Math.cos(a), cy + 11 * Math.sin(a), 5);
                }
                cell(g, cx - 3, cy, 5); cell(g, cx + 4, cy + 2, 5);
                break;
            default:
                g.setColor(new Color(225, 245, 238));
                g.fill(new Ellipse2D.Double(cx - 16, cy - 16, 32, 32));
                g.setColor(new Color(15, 110, 86));
                g.setStroke(new BasicStroke(2f));
                g.draw(new Ellipse2D.Double(cx - 16, cy - 16, 32, 32));
                g.setStroke(new BasicStroke(1f));
                cell(g, cx - 6, cy - 4, 5); cell(g, cx + 3, cy - 7, 5); cell(g, cx - 1, cy + 3, 5);
        }
    }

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

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color pink = new Color(237, 147, 177);
        Color darkPink = new Color(212, 83, 126);
        Color outline = new Color(153, 53, 86);

        // fallopian tubes
        g.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(darkPink);
        g.draw(new QuadCurve2D.Float(212, 168, 150, 128, 108, 186));
        g.draw(new QuadCurve2D.Float(308, 168, 370, 128, 412, 186));
        g.setStroke(new BasicStroke(1f));

        // ovaries
        g.setColor(new Color(250, 199, 117));
        g.fill(new Ellipse2D.Float(72, 188, 56, 38));
        g.fill(new Ellipse2D.Float(392, 188, 56, 38));
        g.setColor(new Color(133, 79, 11));
        g.draw(new Ellipse2D.Float(72, 188, 56, 38));
        g.draw(new Ellipse2D.Float(392, 188, 56, 38));

        // uterus + cavity + thickened lining
        Path2D uterus = new Path2D.Float();
        uterus.moveTo(205, 175); uterus.quadTo(260, 125, 315, 175);
        uterus.lineTo(298, 258); uterus.lineTo(222, 258); uterus.closePath();
        g.setColor(pink); g.fill(uterus);
        g.setColor(outline); g.draw(uterus);

        Path2D cavity = new Path2D.Float();
        cavity.moveTo(237, 176); cavity.quadTo(260, 160, 283, 176);
        cavity.lineTo(268, 240); cavity.lineTo(252, 240); cavity.closePath();
        g.setColor(new Color(251, 234, 240)); g.fill(cavity);

        // cervix and vagina (top part)
        g.setColor(darkPink);
        g.fillRoundRect(240, 258, 40, 22, 6, 6);
        g.setColor(new Color(244, 192, 209));
        g.fillRoundRect(236, 280, 48, 70, 14, 14);

        // embryo stage and position
        int stage; String caption;
        if (p < 0.12)      { stage = 0; caption = "Day 0-1: Fertilization. Sperm and egg fuse to form a zygote."; }
        else if (p < 0.28) { stage = 1; caption = "Day 2: Two-cell stage (cell division begins)."; }
        else if (p < 0.42) { stage = 2; caption = "Day 3: Four-cell stage."; }
        else if (p < 0.58) { stage = 3; caption = "Day 4: Morula, a ball of 8 or more cells."; }
        else if (p < 0.78) { stage = 4; caption = "Day 5-6: Blastocyst enters the uterus."; }
        else               { stage = 4; caption = "Day 6-7: Implantation in the uterine lining."; }

        Point2D pos;
        if (p < 0.12) {
            pos = new Point2D.Double(route[0][0], route[0][1]);
            // sperm converging on the egg
            g.setColor(new Color(12, 68, 124));
            double close = 1 - p / 0.12;
            for (int i = 0; i < 5; i++) {
                double a = i * 1.2 + 0.5;
                double d = 20 + 50 * close;
                g.fill(new Ellipse2D.Double(pos.getX() + d * Math.cos(a) - 3,
                                            pos.getY() + d * Math.sin(a) - 3, 6, 6));
            }
        } else if (p < 0.72) {
            pos = pointAt(route, (p - 0.12) / 0.60);
        } else if (p < 0.82) {
            double f = (p - 0.72) / 0.10;
            pos = new Point2D.Double(route[5][0] + f * (wall[0] - route[5][0]),
                                     route[5][1] + f * (wall[1] - route[5][1]));
        } else {
            pos = new Point2D.Double(wall[0], wall[1]);
            // lining grows around the embryo
            double grow = Math.min(1, (p - 0.82) / 0.12);
            g.setColor(new Color(212, 83, 126, (int) (150 * grow)));
            g.fill(new Ellipse2D.Double(wall[0] - 10 - 8 * grow, wall[1] - 10 - 8 * grow,
                                        20 + 16 * grow, 20 + 16 * grow));
        }
        embryo(g, pos.getX(), pos.getY(), stage);

        // labels
        label(g, 365, 152, 480, 76, "Fallopian tube", false);
        label(g, 448, 205, 480, 125, "Ovary", false);
        label(g, 308, 215, 480, 200, "Uterus", false);
        label(g, 280, 269, 480, 290, "Cervix", false);
        label(g, 284, 330, 480, 340, "Vagina", false);

        // titles
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Fertilization to implantation", 120, 35);
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString(caption, 40, 430);

        // progress bar
        g.setColor(new Color(220, 220, 220));
        g.fillRect(40, 450, 500, 8);
        g.setColor(darkPink);
        g.fillRect(40, 450, (int) (500 * p), 8);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Fertilization and Implantation");
        frame.add(new FertilizationImplantation());
        frame.setSize(680, 540);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}