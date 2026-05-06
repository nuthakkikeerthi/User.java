package database;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileExporter {

    private DatabaseManager db;

    public FileExporter(DatabaseManager db) {
        this.db = db;
    }

    public void exportTransactionHistory() {
        String filename = "library_history_" +
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
                ) + ".txt";

        try {
            FileWriter writer = new FileWriter(filename);
            writer.write("=============================\n");
            writer.write("  LIBRARY TRANSACTION HISTORY\n");
            writer.write("  Generated: " +
                    LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern(
                                    "dd-MM-yyyy HH:mm:ss")) + "\n");
            writer.write("=============================\n\n");

            ResultSet rs = db.getAllTransactions();
            int count = 0;
            while (rs != null && rs.next()) {
                count++;
                writer.write("Transaction #" + count + "\n");
                writer.write("ID      : " +
                        rs.getString("transactionId") + "\n");
                writer.write("Student : " +
                        rs.getString("studentId") + "\n");
                writer.write("Book    : " +
                        rs.getString("bookId") + "\n");
                writer.write("Issued  : " +
                        rs.getString("issueDate") + "\n");
                writer.write("Due     : " +
                        rs.getString("dueDate") + "\n");
                writer.write("Return  : " +
                        rs.getString("returnDate") + "\n");
                writer.write("Status  : " +
                        rs.getString("status") + "\n");
                writer.write("-----------------------------\n");
            }

            writer.write("\nTotal Transactions: " + count);
            writer.close();
            System.out.println("History exported: " + filename);

        } catch (IOException | SQLException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
}
