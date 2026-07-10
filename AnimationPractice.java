import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimationPractice extends JPanel implements ActionListener {

    Dimension screensize = Toolkit.getDefaultToolkit().getScreenSize();
    private final int panelWidth = screensize.width;
    private final int panelHeight = screensize.height;
    private int ballX = 0;
    private int ballY = 0;
    private double rotationAngle = 0;
    private final Timer timer;

    int width = panelWidth;
    int height = panelHeight / 3;
    int centerX = panelWidth / 2;
    int centerY = panelHeight / 2;
    int radius = (height - (2 * 5)) / 2;
    int x = centerX - radius;
    int y = centerY - radius;
    int nuMoFlines = 24;

    public AnimationPractice() {
        this.setPreferredSize(new Dimension(panelWidth, panelHeight));
        this.timer = new Timer(16, this);
        this.timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(new Color(255, 153, 51));
        g2d.fillRect(ballX, ballY, width, height);
        g2d.setColor(Color.WHITE);
        g2d.fillRect(ballX, ballY + height, width, height);
        g2d.setColor(new Color(18, 36, 7));
        g2d.fillRect(ballX, ballY + height + height, width, height);
        g2d.setColor(new Color(0, 0, 128));
        g2d.setStroke(new BasicStroke(5));
        g2d.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        AffineTransform oldTransform = g2d.getTransform();
        g2d.translate(centerX, centerY);
        g2d.rotate(rotationAngle);
        g2d.setStroke(new BasicStroke(2));
        double angleStep = 2 * Math.PI / nuMoFlines;
        for (int i = 0; i < nuMoFlines; i++) {
            double currentAngle = i * angleStep;
            int endX = (int) (radius * Math.cos(currentAngle));
            int endY = (int) (radius * Math.sin(currentAngle));
            g2d.drawLine(0, 0, endX, endY);
        }
        g2d.transform(oldTransform);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        rotationAngle += Math.toRadians(3);
        if (rotationAngle >= 2 * Math.PI) {
            rotationAngle = 0;
        }
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Java Animation Practice");
            AnimationPractice animationPanel = new AnimationPractice();

            frame.add(animationPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setUndecorated(true);
            frame.setVisible(true);
        });
    }
}
