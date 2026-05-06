import database.DatabaseManager;
import gui.LoginScreen;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // Setup default users in database
        DatabaseManager db = new DatabaseManager();

        // Add default librarian
        db.saveUser("L001", "Head Librarian",
                "librarian", "lib123",
                "LIBRARIAN", "Library", 0);

        // Add default students
        db.saveUser("S001", "Raju Kumar",
                "raju2024", "pass123",
                "STUDENT", "CSE", 2);

        db.saveUser("S002", "Priya Sharma",
                "priya2024", "pass456",
                "STUDENT", "CSE", 2);

        // Add default books
        db.saveBook("B001", "Java Complete Reference",
                "Herbert Schildt", "ISBN001",
                "Printed Book", "Shelf A-12");

        db.saveBook("B002", "Head First Java",
                "Kathy Sierra", "ISBN002",
                "EBook", "PDF");

        db.saveBook("B003", "IEEE Software Journal",
                "IEEE", "ISBN003",
                "Journal", "Vol:41 Issue:3");

        // Launch GUI
        SwingUtilities.invokeLater(() -> {
            new LoginScreen(db);
        });
    }
}