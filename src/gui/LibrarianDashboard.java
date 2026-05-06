package gui;

import database.DatabaseManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class LibrarianDashboard extends JFrame {

    private DatabaseManager db;
    private String librarianName;
    private JTable bookTable;
    private DefaultTableModel tableModel;

    public LibrarianDashboard(DatabaseManager db,
                              String librarianName) {
        this.db = db;
        this.librarianName = librarianName;
        setupUI();
    }

    private void setupUI() {
        setTitle("Librarian Dashboard - " + librarianName);
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        // TOP PANEL
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(30, 58, 138));
        topPanel.setBorder(BorderFactory.createEmptyBorder(
                15, 20, 15, 20));

        JLabel titleLabel = new JLabel(
                "📚 Librarian Dashboard");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel nameLabel = new JLabel(
                "Welcome, " + librarianName + "!");
        nameLabel.setForeground(new Color(147, 197, 253));
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(nameLabel, BorderLayout.EAST);

        // BUTTON PANEL
        JPanel btnPanel = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 10, 10));
        btnPanel.setBackground(new Color(21, 32, 58));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(
                5, 10, 5, 10));

        String[] btnNames = {
                "➕ Add Book",
                "📤 Issue Book",
                "📥 Return Book",
                "💰 View Fines",
                "📄 Export History",
                "👥 Add Student"
        };

        Color[] btnColors = {
                new Color(34, 197, 94),
                new Color(79, 142, 247),
                new Color(251, 146, 60),
                new Color(248, 113, 113),
                new Color(167, 139, 250),
                new Color(45, 212, 191)
        };

        for (int i = 0; i < btnNames.length; i++) {
            JButton btn = createButton(btnNames[i], btnColors[i]);
            final int index = i;
            btn.addActionListener(e -> handleButton(index));
            btnPanel.add(btn);
        }

        // TABLE
        String[] columns = {
                "Book ID", "Title", "Author",
                "Type", "Status"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        bookTable = new JTable(tableModel);
        bookTable.setBackground(new Color(21, 32, 58));
        bookTable.setForeground(Color.WHITE);
        bookTable.setFont(new Font("Arial", Font.PLAIN, 13));
        bookTable.setRowHeight(30);
        bookTable.getTableHeader().setBackground(
                new Color(30, 58, 138));
        bookTable.getTableHeader().setForeground(Color.WHITE);
        bookTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13));
        bookTable.setSelectionBackground(
                new Color(79, 142, 247));

        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.getViewport().setBackground(
                new Color(21, 32, 58));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(
                10, 15, 10, 15));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(btnPanel, BorderLayout.CENTER);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);
        loadBooks();
        setVisible(true);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(
                8, 15, 8, 15));
        return btn;
    }

    private void handleButton(int index) {
        switch (index) {
            case 0: new AddBookPanel(db, this); break;
            case 1: new IssueBookPanel(db, this); break;
            case 2: new ReturnBookPanel(db, this); break;
            case 3: new FinePanel(db); break;
            case 4: exportHistory(); break;
            case 5: new AddStudentPanel(db); break;
        }
    }

    public void loadBooks() {
        tableModel.setRowCount(0);
        try {
            ResultSet rs = db.getAllBooks();
            while (rs != null && rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getString("bookId"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("bookType"),
                        rs.getInt("isAvailable") == 1 ?
                                "✅ Available" : "❌ Issued"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading books: " + e.getMessage());
        }
    }

    private void exportHistory() {
        database.FileExporter exporter =
                new database.FileExporter(db);
        exporter.exportTransactionHistory();
        JOptionPane.showMessageDialog(this,
                "History exported successfully!\n" +
                        "Check your project folder for the .txt file");
    }
}