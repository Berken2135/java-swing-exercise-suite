import javax.swing.*;

public class QuestionEight {
    public void createWindow() {
        JFrame frame = new JFrame("Menu Bar with Options");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        openItem.addActionListener(e -> System.out.println("Open selected"));

        saveItem.addActionListener(e -> System.out.println("Save selected"));

        exitItem.addActionListener(e -> {
            System.out.println("Exit selected");
            System.exit(0);
        });

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);

        frame.setJMenuBar(menuBar);

        frame.setVisible(true);
    }
}
