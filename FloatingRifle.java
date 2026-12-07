import javax.swing.*;
import java.awt.*;

public class FloatingRifle extends JPanel {
    private double angle = 0;   // controls the floating motion

    public FloatingRifle() {
        setBackground(new Color(20, 24, 40));

        // update about 60 times per second
        new Timer(16, e -> {
            angle += 0.05;
            repaint();
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // floating offset: moves up and down using sine wave
        int floatY = (int) (Math.sin(angle) * 15);

        int cx = getWidth() / 2;
        int cy = getHeight() / 2 + floatY;

        // shadow (shrinks and grows opposite to the float)
        int shadowW = 260 - floatY * 2;
        g2.setColor(new Color(0, 0, 0, 90));
        g2.fillOval(cx - shadowW / 2, getHeight() / 2 + 90, shadowW, 20);

        // barrel
        g2.setColor(new Color(60, 60, 70));
        g2.fillRect(cx - 40, cy - 6, 200, 10);

        // body
        g2.setColor(new Color(90, 90, 100));
        g2.fillRoundRect(cx - 120, cy - 15, 130, 30, 10, 10);

        // stock
        g2.setColor(new Color(110, 70, 40));
        g2.fillRoundRect(cx - 190, cy - 10, 80, 35, 15, 15);

        // magazine
        g2.setColor(new Color(50, 50, 55));
        g2.fillRect(cx - 60, cy + 15, 22, 30);

        // scope
        g2.setColor(new Color(30, 30, 35));
        g2.fillRoundRect(cx - 80, cy - 35, 80, 18, 8, 8);
        g2.setColor(new Color(100, 200, 255));
        g2.fillOval(cx - 90, cy - 38, 22, 24);

        // title
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Eagle-X Sniper Rifle", cx - 90, 40);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Floating Picture");
        frame.add(new FloatingRifle());
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}