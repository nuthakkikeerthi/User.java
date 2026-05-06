package logic;

import models.Book;
import models.Student;
import models.Transaction;

public class IssueRequestThread implements Runnable {

    private Student student;
    private Book book;
    private LibraryManager manager;
    private String result;

    public IssueRequestThread(Student student,
                              Book book,
                              LibraryManager manager) {
        this.student = student;
        this.book = book;
        this.manager = manager;
        this.result = "";
    }

    @Override
    public void run() {
        try {
            Transaction t = manager.issueBook(student, book);
            result = "SUCCESS: " + student.getName() +
                    " issued " + book.getTitle() +
                    " | Due: " + t.getDueDate();
        } catch (Exception e) {
            result = "FAILED: " + e.getMessage();
        }
    }

    public String getResult() { return result; }
}