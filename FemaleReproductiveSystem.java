import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class FemaleReproductiveSystem extends JPanel {

    public FemaleReproductiveSystem() {
        setBackground(Color.WHITE);
    }

    // draws a label with a dot and a leader line
    private void label(Graphics2D g, int px, int py, int tx, int ty, String text, boolean bold) {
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
        Color lightPink = new Color(244, 192, 209);
        Color darkPink = new Color(212, 83, 126);
        Color outline = new Color(153, 53, 86);
        Color ovaryFill = new Color(250, 199, 117);
        Color ovaryLine = new Color(133, 79, 11);

        // fallopian tubes
        g.setColor(darkPink);
        g.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(new QuadCurve2D.Float(212, 168, 150, 128, 108, 186));
        g.draw(new QuadCurve2D.Float(308, 168, 370, 128, 412, 186));

        // ovaries
        g.setStroke(new BasicStroke(1f));
        g.setColor(ovaryFill);
        g.fill(new Ellipse2D.Float(72, 188, 56, 38));
        g.fill(new Ellipse2D.Float(392, 188, 56, 38));
        g.setColor(ovaryLine);
        g.draw(new Ellipse2D.Float(72, 188, 56, 38));
        g.draw(new Ellipse2D.Float(392, 188, 56, 38));

        // uterus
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

        // uterine cavity
        Path2D cavity = new Path2D.Float();
        cavity.moveTo(237, 176);
        cavity.quadTo(260, 160, 283, 176);
        cavity.lineTo(268, 240);
        cavity.lineTo(252, 240);
        cavity.closePath();
        g.setColor(new Color(251, 234, 240));
        g.fill(cavity);

        // cervix
        g.setColor(darkPink);
        g.fillRoundRect(240, 258, 40, 22, 6, 6);
        g.setColor(outline);
        g.drawRoundRect(240, 258, 40, 22, 6, 6);

        // vagina (highlighted with a thicker outline)
        g.setColor(lightPink);
        g.fillRoundRect(236, 280, 48, 140, 14, 14);
        g.setColor(outline);
        g.setStroke(new BasicStroke(2.5f));
        g.drawRoundRect(236, 280, 48, 140, 14, 14);

        // vaginal opening
        g.setStroke(new BasicStroke(1f));
        g.setColor(darkPink);
        g.fill(new Ellipse2D.Float(236, 416, 48, 16));

        // labels
        label(g, 365, 152, 480, 76, "Fallopian tube", false);
        label(g, 448, 205, 480, 140, "Ovary", false);
        label(g, 308, 200, 480, 200, "Uterus", false);
        label(g, 280, 269, 480, 276, "Cervix", false);
        label(g, 284, 350, 480, 356, "Vagina", true);
        label(g, 284, 424, 480, 430, "Vaginal opening", false);

        // title
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Female Reproductive System (front view)", 120, 35);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Biology Presentation");
        frame.add(new FemaleReproductiveSystem());
        frame.setSize(680, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}