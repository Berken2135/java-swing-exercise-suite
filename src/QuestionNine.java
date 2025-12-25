import javax.swing.*;

public class QuestionNine {
    public void createWindow() {
        JFrame frame = new JFrame("Table Data Viewer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);

        String[][] data = {
                {"1", "Alice", "22", "A"},
                {"2", "Bob", "23", "B"},
                {"3", "Charlie", "21", "A"},
                {"4", "Diana", "24", "C"}
        };
        String[] columnNames = {"ID", "Name", "Age", "Grade"};

        JTable table = new JTable(data, columnNames);

        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane);

        frame.setVisible(true);
    }
}
