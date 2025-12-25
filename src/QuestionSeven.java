import javax.swing.*;
import java.awt.event.ItemEvent;

public class QuestionSeven {
    public void createWindow() {
        JFrame frame = new JFrame("Toggle Visibility");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        JLabel label = new JLabel("This text can be toggled!");
        JCheckBox checkBox = new JCheckBox("Show/Hide Label");

        label.setVisible(true);

        checkBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                label.setVisible(true);
            } else {
                label.setVisible(false);
            }
        });

        frame.add(checkBox);
        frame.add(label);

        frame.setVisible(true);
    }
}
