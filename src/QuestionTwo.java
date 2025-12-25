import javax.swing.*;

public class QuestionTwo {
    public void createWindow() {
        JFrame frame = new JFrame("Add a Button");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JButton button = new JButton("Click Me");
        frame.add(button);

        button.addActionListener(e -> System.out.println("Button Clicked"));

        frame.setVisible(true);
    }
}
