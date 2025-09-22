import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ModernTodoList {
    private DefaultListModel<String> taskModel;
    private JList<String> taskList;

    public ModernTodoList() {
        // Frame
        JFrame frame = new JFrame("💡 My To-Do List");
        frame.setSize(450, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(245, 245, 245));

        // Top Panel
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(245, 245, 245));
        topPanel.setLayout(new BorderLayout(5,5));
        JTextField taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 16));
        JButton addButton = new JButton("➕ Add");
        addButton.setBackground(new Color(102, 204, 255));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // Task List
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 16));
        taskList.setSelectionBackground(new Color(102, 204, 255));
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(245, 245, 245));
        JButton removeButton = new JButton("🗑 Remove");
        removeButton.setBackground(new Color(255, 102, 102));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);
        JButton clearButton = new JButton("🧹 Clear All");
        clearButton.setBackground(new Color(255, 153, 51));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        bottomPanel.add(removeButton);
        bottomPanel.add(clearButton);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // Add components
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Actions
        addButton.addActionListener(e -> addTask(taskField));
        removeButton.addActionListener(e -> removeTask());
        clearButton.addActionListener(e -> taskModel.clear());
        taskField.addActionListener(e -> addButton.doClick());

        frame.setVisible(true);
    }

    private void addTask(JTextField taskField) {
        String task = taskField.getText().trim();
        if (!task.isEmpty()) {
            taskModel.addElement(task);
            taskField.setText("");
        }
    }

    private void removeTask() {
        int selected = taskList.getSelectedIndex();
        if (selected != -1) taskModel.remove(selected);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ModernTodoList::new);
    }
}
