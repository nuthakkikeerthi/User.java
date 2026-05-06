package gui;

import database.DatabaseManager;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBookPanel extends JDialog {

    private DatabaseManager db;
    private LibrarianDashboard parent;

    public ReturnBookPanel(DatabaseManager db,
                           LibrarianDashboard parent) {
        this.db = db;
        this.parent = parent;
        setupUI();
    }

    private void setupUI() {
        setTitle("Return Book");
        setSize(420, 350);
        setModal(true);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(15, 23, 42));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(251, 146, 60));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(
                12, 0, 12, 0));
        JLabel title = new JLabel("📥 Return Book");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        titlePanel.add(title);

        JPanel formPanel = new JPanel(
                new GridLayout(5, 1, 8, 8));
        formPanel.setBackground(new Color(15, 23, 42));
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                20, 30, 20, 30));

        JTextField transIdField = createField(
                "Transaction ID (e.g. TXN123456)");
        JLabel statusLabel = new JLabel("");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        statusLabel.setForeground(Color.WHITE);

        JButton checkBtn = new JButton("🔍 Check Transaction");
        checkBtn.setBackground(new Color(79, 142, 247));
        checkBtn.setForeground(Color.WHITE);
        checkBtn.setFont(new Font("Arial", Font.BOLD, 13));
        checkBtn.setFocusPainted(false);
        checkBtn.setBorderPainted(false);

        JButton returnBtn = new JButton("📥 Confirm Return");
        returnBtn.setBackground(new Color(251, 146, 60));
        returnBtn.setForeground(Color.WHITE);
        returnBtn.setFont(new Font("Arial", Font.BOLD, 14));
        returnBtn.setFocusPainted(false);
        returnBtn.setBorderPainted(false);
        returnBtn.setEnabled(false);

        final String[] currentTransId = {""};
        final long[] daysOverdue = {0};

        checkBtn.addActionListener(e -> {
            String transId = transIdField.getText().trim();
            if (transId.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter Transaction ID!");
                return;
            }
            try {
                ResultSet rs = db.getAllTransactions();
                boolean found = false;
                while (rs != null && rs.next()) {
                    if (rs.getString("transactionId")
                            .equals(transId) &&
                            rs.getString("status")
                                    .equals("ACTIVE")) {
                        found = true;
                        currentTransId[0] = transId;
                        String dueDateStr =
                                rs.getString("dueDate");
                        LocalDate dueDate =
                                LocalDate.parse(dueDateStr);
                        LocalDate today = LocalDate.now();
                        daysOverdue[0] = ChronoUnit.DAYS
                                .between(dueDate, today);

                        if (daysOverdue[0] > 0) {
                            double fine = daysOverdue[0] * 5.0;
                            statusLabel.setText(
                                    "⚠️ Overdue by " +
                                            daysOverdue[0] +
                                            " days! Fine: Rs." + fine);
                            statusLabel.setForeground(
                                    new Color(248, 113, 113));
                        } else {
                            statusLabel.setText(
                                    "✅ On time return!");
                            statusLabel.setForeground(
                                    new Color(34, 197, 94));
                        }
                        returnBtn.setEnabled(true);
                        break;
                    }
                }
                if (!found) {
                    statusLabel.setText(
                            "Transaction not found or " +
                                    "already returned!");
                    statusLabel.setForeground(
                            new Color(248, 113, 113));
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
            }
        });

        returnBtn.addActionListener(e -> {
            try {
                db.updateTransaction(currentTransId[0],
                        LocalDate.now().toString(), "RETURNED");

                if (daysOverdue[0] > 0) {
                    double fine = daysOverdue[0] * 5.0;
                    String fineId = "FINE" +
                            System.currentTimeMillis();
                    db.saveFine(fineId, currentTransId[0],
                            "", daysOverdue[0], fine);
                    JOptionPane.showMessageDialog(this,
                            "Book returned!\n" +
                                    "Fine of Rs." + fine +
                                    " has been recorded!");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Book returned successfully! " +
                                    "No fine.");
                }
                parent.loadBooks();
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
            }
        });

        formPanel.add(transIdField);
        formPanel.add(checkBtn);
        formPanel.add(statusLabel);
        formPanel.add(new JLabel());
        formPanel.add(returnBtn);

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
                        new Color(251, 146, 60), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        return field;
    }
}