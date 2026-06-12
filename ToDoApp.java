import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addButton, deleteButton;
    DefaultListModel<String> listModel;
    JList<String> taskList;

    public ToDoApp() {

        // Frame settings
        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Text field
        taskField = new JTextField(20);

        // Buttons
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        // Register listeners
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);

        // List Model and JList
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);

        // Scroll Pane
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Top Panel
        JPanel topPanel = new JPanel();
        topPanel.add(taskField);
        topPanel.add(addButton);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        // Layout
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a task."
                );
            }
        }

        if (e.getSource() == deleteButton) {

            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a task to delete."
                );
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ToDoApp();
        });
    }
}