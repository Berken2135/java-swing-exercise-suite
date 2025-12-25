import javax.swing.*;
import java.awt.*;

public class QuestionTen extends JPanel {
    public void createWindow() {
        JFrame frame = new JFrame("Custom Panel Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        QuestionTen panel = new QuestionTen();
        frame.add(panel);

        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Ensures the panel is properly rendered before custom painting

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(Color.BLUE);
        g2d.fillRect(50, 50, 150, 100);

        g2d.setColor(Color.RED);
        g2d.fillOval(250, 50, 100, 100);
    }
}

