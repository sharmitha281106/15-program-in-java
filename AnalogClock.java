import javax.swing.*;
import java.awt.*;
import java.util.Calendar;

public class AnalogClock extends JPanel {

    public AnalogClock() {
        Timer timer = new Timer(1000, e -> repaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int radius = Math.min(width, height) / 2 - 20;
        int centerX = width / 2;
        int centerY = height / 2;
        g2d.setColor(Color.WHITE);
        g2d.fillOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);
        Calendar now = Calendar.getInstance();
        int hour = now.get(Calendar.HOUR);
        int minute = now.get(Calendar.MINUTE);
        int second = now.get(Calendar.SECOND);
        drawHand(g2d, centerX, centerY, (hour + minute / 60.0) * 30, radius * 0.5, Color.BLACK, 6); 
        drawHand(g2d, centerX, centerY, minute * 6, radius * 0.8, Color.BLACK, 4);                 
        drawHand(g2d, centerX, centerY, second * 6, radius * 0.9, Color.RED, 2);                  
    }

    private void drawHand(Graphics2D g2d, int x, int y, double angle, double length, Color color, int thickness) {
        double radians = Math.toRadians(angle - 90);
        int x2 = (int) (x + Math.cos(radians) * length);
        int y2 = (int) (y + Math.sin(radians) * length);

        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(thickness));
        g2d.drawLine(x, y, x2, y2);
    }
public static void main(String[] args) {
JFrame frame = new JFrame("Analog Clock");
        AnalogClock clock = new AnalogClock();
        frame.add(clock);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // center screen
        frame.setVisible(true);
    }
}


