import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ContactBook extends JFrame implements ActionListener {

    DefaultListModel<String> listModel;
    JList<String> contactList;

    JTextField nameField, phoneField;
    JButton addBtn, editBtn, deleteBtn;

    public ContactBook() {
        setTitle("Contact Book");
        setSize(400, 350);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Top Panel (Input)
        JPanel topPanel = new JPanel(new GridLayout(2, 2, 5, 5));

        topPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        topPanel.add(phoneField);

        add(topPanel, BorderLayout.NORTH);

        // Center (List)
        listModel = new DefaultListModel<>();
        contactList = new JList<>(listModel);
        add(new JScrollPane(contactList), BorderLayout.CENTER);

        // Bottom Panel (Buttons)
        JPanel bottomPanel = new JPanel();

        addBtn = new JButton("Add");
        editBtn = new JButton("Edit");
        deleteBtn = new JButton("Delete");

        addBtn.addActionListener(this);
        editBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        bottomPanel.add(addBtn);
        bottomPanel.add(editBtn);
        bottomPanel.add(deleteBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // ADD
        if (e.getSource() == addBtn) {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (!name.isEmpty() && !phone.isEmpty()) {
                listModel.addElement(name + " - " + phone);
                nameField.setText("");
                phoneField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter name & phone!");
            }
        }

        // EDIT
        if (e.getSource() == editBtn) {
            int index = contactList.getSelectedIndex();

            if (index != -1) {
                String name = nameField.getText().trim();
                String phone = phoneField.getText().trim();

                if (!name.isEmpty() && !phone.isEmpty()) {
                    listModel.set(index, name + " - " + phone);
                } else {
                    JOptionPane.showMessageDialog(this, "Enter new details!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Select contact to edit!");
            }
        }

        // DELETE
        if (e.getSource() == deleteBtn) {
            int index = contactList.getSelectedIndex();

            if (index != -1) {
                listModel.remove(index);
            } else {
                JOptionPane.showMessageDialog(this, "Select contact to delete!");
            }
        }
    }

    public static void main(String[] args) {
        new ContactBook();
    }
}
