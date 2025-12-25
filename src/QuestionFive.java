import javax.swing.*;

public class QuestionFive {
    public void createWindow() {
        JFrame frame = new JFrame("ComboBox Dropdown Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        String[] items = {"Option 1", "Option 2", "Option 3", "Option 4"};
        JComboBox<String> comboBox = new JComboBox<>(items);
        JLabel label = new JLabel("Selected: None");

        comboBox.addActionListener(e -> {
            String selectedItem = (String) comboBox.getSelectedItem();
            label.setText("Selected: " + selectedItem);
        });

        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(comboBox);
        frame.add(label);

        frame.setVisible(true);
    }
}