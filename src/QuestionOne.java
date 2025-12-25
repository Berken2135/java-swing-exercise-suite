import javax.swing.*;

public class QuestionOne {
    public void createWindow() {
        JFrame frame = new JFrame("Basic Window");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JLabel label = new JLabel("Hello, Swing!", SwingConstants.CENTER);
        frame.add(label);

        frame.setVisible(true);

    }
}
