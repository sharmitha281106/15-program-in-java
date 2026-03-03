import javax.swing.*;
import java.awt.*;

public class ShapeDrawer extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); 

       
        g.setColor(Color.PINK);
        g.fillRect(50, 50, 150, 100); 

        
        g.setColor(Color.BLUE);
        g.drawRect(250, 50, 100, 100);

       
        g.setColor(Color.ORANGE);
        g.fillOval(50, 200, 100, 100);

       
        g.setColor(Color.RED);
        g.drawArc(250, 200, 100, 100, 0, 180);

        
        g.setColor(Color.BLACK);
        g.drawLine(50, 350, 350, 350);

        
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Java Graphics Shapes", 100, 30);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Shape Drawing Demo");
        ShapeDrawer panel = new ShapeDrawer();

        frame.add(panel);
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}