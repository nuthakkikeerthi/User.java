package gui;

import database.DatabaseManager;
import javax.swing.*;
import java.awt.*;

public class AddStudentPanel extends JDialog {

    private DatabaseManager db;

    public AddStudentPanel(DatabaseManager db) {
        this.db = db;
        setupUI();
    }

    private void setupUI() {
        setTitle("Add New Student");
        setSize(400, 400);
        setModal(true);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(15, 23, 42));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(45, 212, 191));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(
                12, 0, 12, 0));
        JLabel title = new JLabel("👥 Add New Student");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        titlePanel.add(title);

        JPanel formPanel = new JPanel(
                new GridLayout(8, 1, 5, 5));
        formPanel.setBackground(new Color(15, 23, 42));
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                15, 30, 15, 30));

        JTextField idField = createField("Student ID (e.g. S003)");
        JTextField nameField = createField("Full Name");
        JTextField userField = createField("Username");
        JTextField passField = createField("Password");
        JTextField deptField = createField(
                "Department (e.g. CSE)");
        JTextField yearField = createField("Year (1/2/3/4)");

        JButton addBtn = new JButton("➕ Add Student");
        addBtn.setBackground(new Color(45, 212, 191));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setFocusPainted(false);
        addBtn.setBorderPainted(false);
        addBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String user = userField.getText().trim();
            String pass = passField.getText().trim();
            String dept = deptField.getText().trim();
            int year = 1;
            try {
                year = Integer.parseInt(
                        yearField.getText().trim());
            } catch (NumberFormatException ex) {
                year = 1;
            }

            if (id.isEmpty() || name.isEmpty() ||
                    user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all required fields!");
                return;
            }

            db.saveUser(id, name, user, pass,
                    "STUDENT", dept, year);
            JOptionPane.showMessageDialog(this,
                    "Student added successfully!");
            dispose();
        });

        formPanel.add(idField);
        formPanel.add(nameField);
        formPanel.add(userField);
        formPanel.add(passField);
        formPanel.add(deptField);
        formPanel.add(yearField);
        formPanel.add(addBtn);

        add(titlePanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JTextField createField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setBackground(new Color(21, 32, 58));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(45, 212, 191), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        field.setToolTipText(placeholder);
        return field;
    }
}