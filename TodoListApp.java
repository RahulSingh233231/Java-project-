import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TodoListApp extends JFrame implements ActionListener {

    DefaultListModel<String> listModel;
    JList<String> taskList;
    JTextField taskField;
    JButton addBtn, deleteBtn;

    public TodoListApp() {
        setTitle("To-Do List");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top Panel (Input + Add)
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        taskField = new JTextField();
        addBtn = new JButton("Add Task");
        addBtn.addActionListener(this);

        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // List Model + JList
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        // Bottom Panel (Delete)
        JPanel bottomPanel = new JPanel();
        deleteBtn = new JButton("Delete Selected");
        deleteBtn.addActionListener(this);
        bottomPanel.add(deleteBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // Add Task
        if (e.getSource() == addBtn) {
            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a task!");
            }
        }

        // Delete Task
        if (e.getSource() == deleteBtn) {
            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task to delete!");
            }
        }
    }

    public static void main(String[] args) {
        new TodoListApp();
    }
}
