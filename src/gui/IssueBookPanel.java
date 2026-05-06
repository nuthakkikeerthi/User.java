package gui;

import database.DatabaseManager;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.time.LocalDate;

public class IssueBookPanel extends JDialog {

    private DatabaseManager db;
    private LibrarianDashboard parent;

    public IssueBookPanel(DatabaseManager db,
                          LibrarianDashboard parent) {
        this.db = db;
        this.parent = parent;
        setupUI();
    }

    private void setupUI() {
        setTitle("Issue Book");
        setSize(420, 380);
        setModal(true);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(15, 23, 42));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(79, 142, 247));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(
                12, 0, 12, 0));
        JLabel title = new JLabel("📤 Issue Book to Student");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        titlePanel.add(title);

        JPanel formPanel = new JPanel(
                new GridLayout(7, 1, 8, 8));
        formPanel.setBackground(new Color(15, 23, 42));
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                20, 30, 20, 30));

        JTextField studentIdField = createField(
                "Student ID (e.g. S001)");
        JTextField bookIdField = createField(
                "Book ID (e.g. B001)");

        LocalDate dueDate = LocalDate.now().plusDays(14);
        JLabel dueDateLabel = new JLabel(
                "Due Date: " + dueDate + " (14 days from today)");
        dueDateLabel.setForeground(new Color(34, 197, 94));
        dueDateLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel fineLabel = new JLabel(
                "Fine if late: Rs.5 per day");
        fineLabel.setForeground(new Color(251, 146, 60));
        fineLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton issueBtn = new JButton("📤 Issue Book");
        issueBtn.setBackground(new Color(79, 142, 247));
        issueBtn.setForeground(Color.WHITE);
        issueBtn.setFont(new Font("Arial", Font.BOLD, 14));
        issueBtn.setFocusPainted(false);
        issueBtn.setBorderPainted(false);
        issueBtn.addActionListener(e -> {
            String studentId = studentIdField.getText().trim();
            String bookId = bookIdField.getText().trim();

            if (studentId.isEmpty() || bookId.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter Student ID and Book ID!");
                return;
            }

            try {
                ResultSet bookRs = db.getAllBooks();
                boolean bookFound = false;
                boolean bookAvailable = false;

                while (bookRs != null && bookRs.next()) {
                    if (bookRs.getString("bookId")
                            .equals(bookId)) {
                        bookFound = true;
                        bookAvailable =
                                bookRs.getInt("isAvailable") == 1;
                        break;
                    }
                }

                if (!bookFound) {
                    JOptionPane.showMessageDialog(this,
                            "Book ID not found!");
                    return;
                }

                if (!bookAvailable) {
                    JOptionPane.showMessageDialog(this,
                            "Sorry! This book is already issued!");
                    return;
                }

                String transId = "TXN" +
                        System.currentTimeMillis();
                db.saveTransaction(transId, studentId, bookId,
                        LocalDate.now().toString(),
                        dueDate.toString());
                db.updateBookAvailability(bookId, false);

                JOptionPane.showMessageDialog(this,
                        "Book issued successfully!\n" +
                                "Transaction ID: " + transId + "\n" +
                                "Due Date: " + dueDate);
                parent.loadBooks();
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
            }
        });

        formPanel.add(studentIdField);
        formPanel.add(bookIdField);
        formPanel.add(dueDateLabel);
        formPanel.add(fineLabel);
        formPanel.add(new JLabel());
        formPanel.add(issueBtn);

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
                        new Color(79, 142, 247), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        field.setToolTipText(placeholder);
        return field;
    }
}