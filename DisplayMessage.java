import javax.swing.*;
import java.awt.*;

public class DisplayMessage extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Font f1 = new Font("Serif", Font.BOLD, 20);
        g.setFont(f1);
        g.setColor(Color.red);
        g.drawString("Welcome to Java Applets!", 50, 50);

        Font f2 = new Font("SansSerif", Font.ITALIC, 30);
        g.setFont(f2);
        g.setColor(Color.blue);
        g.drawString("Learning Graphics is fun.", 50, 120);

        Font f3 = new Font("Monospaced", Font.PLAIN, 25);
        g.setFont(f3);
        g.setColor(new Color(34, 139, 34));
        g.drawString("Custom Colors and Fonts!", 50, 190);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Display Message");
        DisplayMessage panel = new DisplayMessage();

        frame.add(panel);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
