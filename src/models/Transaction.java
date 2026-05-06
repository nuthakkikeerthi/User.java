package models;

import java.time.LocalDate;

public class Transaction {

    private String transactionId;
    private String studentId;
    private String bookId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;

    public Transaction(String transactionId,
                       String studentId, String bookId) {
        this.transactionId = transactionId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.issueDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14);
        this.status = "ACTIVE";
    }

    public String getTransactionId() { return transactionId; }
    public String getStudentId() { return studentId; }
    public String getBookId() { return bookId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate) &&
                status.equals("ACTIVE");
    }

    public long getDaysOverdue() {
        if (returnDate != null) {
            return returnDate.toEpochDay() - dueDate.toEpochDay();
        }
        return LocalDate.now().toEpochDay() - dueDate.toEpochDay();
    }
}