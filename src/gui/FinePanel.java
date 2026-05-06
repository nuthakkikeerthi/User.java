package gui;

import database.DatabaseManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class FinePanel extends JDialog {

    private DatabaseManager db;
    private JTable fineTable;
    private DefaultTableModel tableModel;

    public FinePanel(DatabaseManager db) {
        this.db = db;
        setupUI();
    }

    private void setupUI() {
        setTitle("Fine Management");
        setSize(700, 450);
        setModal(true);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(15, 23, 42));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(220, 38, 38));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(
                12, 0, 12, 0));
        JLabel title = new JLabel("💰 Fine Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        titlePanel.add(title);

        String[] columns = {
                "Fine ID", "Transaction ID",
                "Student ID", "Days Overdue",
                "Amount", "Status"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        fineTable = new JTable(tableModel);
        fineTable.setBackground(new Color(21, 32, 58));
        fineTable.setForeground(Color.WHITE);
        fineTable.setFont(new Font("Arial", Font.PLAIN, 13));
        fineTable.setRowHeight(30);
        fineTable.getTableHeader().setBackground(
                new Color(220, 38, 38));
        fineTable.getTableHeader().setForeground(Color.WHITE);
        fineTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(fineTable);
        scrollPane.getViewport().setBackground(
                new Color(21, 32, 58));

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(15, 23, 42));

        JButton markPaidBtn = new JButton("✅ Mark as Paid");
        markPaidBtn.setBackground(new Color(34, 197, 94));
        markPaidBtn.setForeground(Color.WHITE);
        markPaidBtn.setFont(new Font("Arial", Font.BOLD, 13));
        markPaidBtn.setFocusPainted(false);
        markPaidBtn.setBorderPainted(false);
        markPaidBtn.addActionListener(e -> {
            int row = fineTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Please select a fine to mark as paid!");
                return;
            }
            String fineId = (String) tableModel
                    .getValueAt(row, 0);
            db.markFinePaid(fineId);
            JOptionPane.showMessageDialog(this,
                    "Fine marked as paid!");
            loadFines();
        });

        btnPanel.add(markPaidBtn);

        add(titlePanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        loadFines();
        setVisible(true);
    }

    private void loadFines() {
        tableModel.setRowCount(0);
        try {
            ResultSet rs = db.getUnpaidFines();
            while (rs != null && rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getString("fineId"),
                        rs.getString("transactionId"),
                        rs.getString("studentId"),
                        rs.getLong("daysOverdue"),
                        "Rs." + rs.getDouble("fineAmount"),
                        "⚠️ Unpaid"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }
}