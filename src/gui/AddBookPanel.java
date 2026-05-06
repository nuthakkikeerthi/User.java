package gui;

import database.DatabaseManager;
import javax.swing.*;
import java.awt.*;

public class AddBookPanel extends JDialog {

    private DatabaseManager db;
    private LibrarianDashboard parent;

    public AddBookPanel(DatabaseManager db,
                        LibrarianDashboard parent) {
        this.db = db;
        this.parent = parent;
        setupUI();
    }

    private void setupUI() {
        setTitle("Add New Book");
        setSize(400, 420);
        setModal(true);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(15, 23, 42));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 58, 138));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(
                12, 0, 12, 0));
        JLabel title = new JLabel("➕ Add New Book");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        titlePanel.add(title);

        JPanel formPanel = new JPanel(
                new GridLayout(8, 1, 5, 5));
        formPanel.setBackground(new Color(15, 23, 42));
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                15, 30, 15, 30));

        JTextField bookIdField = createField("Book ID (e.g. B004)");
        JTextField titleField = createField("Book Title");
        JTextField authorField = createField("Author Name");
        JTextField isbnField = createField("ISBN Number");
        JTextField extraField = createField(
                "Extra Info (Shelf/Format/Volume)");

        String[] types = {
                "Printed Book", "EBook", "Journal"
        };
        JComboBox<String> typeBox = new JComboBox<>(types);
        typeBox.setFont(new Font("Arial", Font.PLAIN, 13));
        typeBox.setBackground(new Color(21, 32, 58));
        typeBox.setForeground(Color.WHITE);

        JButton addBtn = new JButton("➕ Add Book");
        addBtn.setBackground(new Color(34, 197, 94));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setFocusPainted(false);
        addBtn.setBorderPainted(false);
        addBtn.addActionListener(e -> {
            String bookId = bookIdField.getText().trim();
            String bookTitle = titleField.getText().trim();
            String author = authorField.getText().trim();
            String isbn = isbnField.getText().trim();
            String type = (String) typeBox.getSelectedItem();
            String extra = extraField.getText().trim();

            if (bookId.isEmpty() || bookTitle.isEmpty() ||
                    author.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all required fields!");
                return;
            }

            db.saveBook(bookId, bookTitle, author,
                    isbn, type, extra);
            JOptionPane.showMessageDialog(this,
                    "Book added successfully!");
            parent.loadBooks();
            dispose();
        });

        formPanel.add(bookIdField);
        formPanel.add(titleField);
        formPanel.add(authorField);
        formPanel.add(isbnField);
        formPanel.add(typeBox);
        formPanel.add(extraField);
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
                        new Color(79, 142, 247), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        field.setToolTipText(placeholder);
        return field;
    }
}