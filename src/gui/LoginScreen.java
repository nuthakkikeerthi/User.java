package gui;

import database.DatabaseManager;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class LoginScreen extends JFrame {

    private DatabaseManager db;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public LoginScreen(DatabaseManager db) {
        this.db = db;
        setupUI();
    }

    private void setupUI() {
        setTitle("Library Management System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        // TITLE PANEL
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 58, 138));
        JLabel titleLabel = new JLabel(
                "📚 Library Management System");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titlePanel.add(titleLabel);

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        formPanel.setBackground(new Color(15, 23, 42));
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                20, 40, 20, 40));

        // USERNAME
        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(79, 142, 247), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        // PASSWORD
        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(79, 142, 247), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        // LOGIN BUTTON
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBackground(new Color(79, 142, 247));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> handleLogin());

        // MESSAGE LABEL
        messageLabel = new JLabel("", JLabel.CENTER);
        messageLabel.setForeground(new Color(248, 113, 113));
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        formPanel.add(userLabel);
        formPanel.add(usernameField);
        formPanel.add(passLabel);
        formPanel.add(passwordField);
        formPanel.add(loginBtn);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(messageLabel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText(
                    "Please enter username and password!");
            return;
        }

        try {
            ResultSet rs = db.checkLogin(username, password);
            if (rs != null && rs.next()) {
                String role = rs.getString("role");
                String name = rs.getString("name");
                String userId = rs.getString("userId");
                dispose();

                if (role.equals("LIBRARIAN")) {
                    new LibrarianDashboard(db, name);
                } else {
                    new StudentDashboard(db, userId, name);
                }
            } else {
                messageLabel.setText(
                        "Invalid username or password!");
            }
        } catch (Exception e) {
            messageLabel.setText("Error: " + e.getMessage());
        }
    }
}