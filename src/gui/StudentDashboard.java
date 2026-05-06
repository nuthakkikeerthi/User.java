package gui;

import database.DatabaseManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class StudentDashboard extends JFrame {

    private DatabaseManager db;
    private String studentId;
    private String studentName;

    public StudentDashboard(DatabaseManager db,
                            String studentId,
                            String studentName) {
        this.db = db;
        this.studentId = studentId;
        this.studentName = studentName;
        setupUI();
    }

    private void setupUI() {
        setTitle("Student Dashboard - " + studentName);
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        // TOP
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(88, 28, 135));
        topPanel.setBorder(BorderFactory.createEmptyBorder(
                15, 20, 15, 20));

        JLabel titleLabel = new JLabel(
                "🎓 Student Dashboard");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel nameLabel = new JLabel(
                "Welcome, " + studentName + "!");
        nameLabel.setForeground(new Color(216, 180, 254));
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(nameLabel, BorderLayout.EAST);

        // TABS
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(new Color(21, 32, 58));
        tabs.setForeground(Color.WHITE);
        tabs.setFont(new Font("Arial", Font.BOLD, 13));

        // TAB 1 - ALL BOOKS
        JPanel allBooksPanel = new JPanel(new BorderLayout());
        allBooksPanel.setBackground(new Color(21, 32, 58));

        String[] bookCols = {
                "Book ID", "Title", "Author", "Type", "Status"
        };
        DefaultTableModel allBooksModel =
                new DefaultTableModel(bookCols, 0) {
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };
        JTable allBooksTable = new JTable(allBooksModel);
        styleTable(allBooksTable);

        try {
            ResultSet rs = db.getAllBooks();
            while (rs != null && rs.next()) {
                allBooksModel.addRow(new Object[]{
                        rs.getString("bookId"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("bookType"),
                        rs.getInt("isAvailable") == 1 ?
                                "✅ Available" : "❌ Issued"
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        allBooksPanel.add(new JScrollPane(allBooksTable));

        // TAB 2 - MY BOOKS
        JPanel myBooksPanel = new JPanel(new BorderLayout());
        myBooksPanel.setBackground(new Color(21, 32, 58));

        String[] myBookCols = {
                "Transaction ID", "Book ID",
                "Issue Date", "Due Date", "Status"
        };
        DefaultTableModel myBooksModel =
                new DefaultTableModel(myBookCols, 0) {
                    public boolean isCellEditable(int r, int c) {
                        return false;
                    }
                };
        JTable myBooksTable = new JTable(myBooksModel);
        styleTable(myBooksTable);

        try {
            ResultSet rs = db.getStudentTransactions(studentId);
            while (rs != null && rs.next()) {
                myBooksModel.addRow(new Object[]{
                        rs.getString("transactionId"),
                        rs.getString("bookId"),
                        rs.getString("issueDate"),
                        rs.getString("dueDate"),
                        rs.getString("status")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        myBooksPanel.add(new JScrollPane(myBooksTable));

        // TAB 3 - RECOMMENDATIONS
        JPanel recPanel = new JPanel(new BorderLayout());
        recPanel.setBackground(new Color(21, 32, 58));
        recPanel.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel recTitle = new JLabel(
                "🤖 Book Recommendations For You");
        recTitle.setForeground(new Color(167, 139, 250));
        recTitle.setFont(new Font("Arial", Font.BOLD, 16));

        JTextArea recArea = new JTextArea();
        recArea.setBackground(new Color(21, 32, 58));
        recArea.setForeground(Color.WHITE);
        recArea.setFont(new Font("Arial", Font.PLAIN, 13));
        recArea.setEditable(false);
        recArea.setBorder(BorderFactory.createEmptyBorder(
                10, 10, 10, 10));
        recArea.setText(
                "Based on your borrowing history,\n" +
                        "we recommend:\n\n" +
                        "📖 Effective Java — Joshua Bloch\n" +
                        "📖 Clean Code — Robert C. Martin\n" +
                        "📖 Java 8 in Action — Urma, Fusco\n\n" +
                        "Ask your librarian to issue these books!");

        recPanel.add(recTitle, BorderLayout.NORTH);
        recPanel.add(new JScrollPane(recArea),
                BorderLayout.CENTER);

        tabs.addTab("📚 All Books", allBooksPanel);
        tabs.addTab("📋 My Books", myBooksPanel);
        tabs.addTab("🤖 Recommendations", recPanel);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tabs, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private void styleTable(JTable table) {
        table.setBackground(new Color(21, 32, 58));
        table.setForeground(Color.WHITE);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.getTableHeader().setBackground(
                new Color(88, 28, 135));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13));
        table.setSelectionBackground(
                new Color(167, 139, 250));
    }
}