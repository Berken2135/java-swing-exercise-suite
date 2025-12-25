import javax.swing.*;
import java.awt.*;

public class QuestionThree {
    public void createWindow() {
        JFrame frame = new JFrame("Input Field and Label");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter text and press Enter:");
        JTextField textField = new JTextField(20);

        textField.addActionListener(e -> {
            label.setText("You entered: " + textField.getText());
        });

        frame.add(textField);
        frame.add(label);

        frame.setVisible(true);
    }
}
