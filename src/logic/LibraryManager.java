package logic;

import exceptions.BookUnavailableException;
import exceptions.OverdueException;
import interfaces.Borrowable;
import models.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LibraryManager implements Borrowable {

    private List<Book> books;
    private List<Student> students;
    private List<Transaction> transactions;
    private List<Fine> fines;

    public LibraryManager() {
        this.books = new ArrayList<>();
        this.students = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.fines = new ArrayList<>();
    }

    // ADD BOOK
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // ADD STUDENT
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added: " + student.getName());
    }

    // ISSUE BOOK
    @Override
    public synchronized Transaction issueBook(Student student, Book book)
            throws BookUnavailableException {

        if (!book.isAvailable()) {
            throw new BookUnavailableException(book.getTitle());
        }

        if (!student.canBorrow()) {
            throw new BookUnavailableException(
                    "Borrowing limit reached for " + student.getName());
        }

        String transId = "TXN" + System.currentTimeMillis();
        Transaction transaction = new Transaction(
                transId, student.getUserId(), book.getBookId());

        book.setAvailable(false);
        student.incrementBorrowCount();
        transactions.add(transaction);

        System.out.println("Issued: " + book.getTitle() +
                " to " + student.getName() +
                " | Due: " + transaction.getDueDate());
        return transaction;
    }

    // RETURN BOOK
    @Override
    public boolean returnBook(Transaction transaction)
            throws OverdueException {

        transaction.setReturnDate(LocalDate.now());
        transaction.setStatus("RETURNED");

        Book book = findBookById(transaction.getBookId());
        Student student = findStudentById(transaction.getStudentId());

        if (book != null) book.setAvailable(true);
        if (student != null) student.decrementBorrowCount();

        long daysOverdue = transaction.getDaysOverdue();

        if (daysOverdue > 0) {
            double fineAmount = calculateFine(transaction);
            String fineId = "FINE" + System.currentTimeMillis();
            Fine fine = new Fine(fineId,
                    transaction.getTransactionId(),
                    transaction.getStudentId(),
                    daysOverdue);
            fines.add(fine);
            throw new OverdueException(daysOverdue, fineAmount);
        }

        System.out.println("Book returned successfully!");
        return true;
    }

    // CALCULATE FINE
    @Override
    public double calculateFine(Transaction transaction) {
        long daysOverdue = transaction.getDaysOverdue();
        if (daysOverdue > 0) {
            return daysOverdue * Fine.RATE_PER_DAY;
        }
        return 0.0;
    }

    // FIND BOOK BY ID
    public Book findBookById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) return b;
        }
        return null;
    }

    // FIND STUDENT BY ID
    public Student findStudentById(String studentId) {
        for (Student s : students) {
            if (s.getUserId().equals(studentId)) return s;
        }
        return null;
    }

    // GETTERS
    public List<Book> getBooks() { return books; }
    public List<Student> getStudents() { return students; }
    public List<Transaction> getTransactions() { return transactions; }
    public List<Fine> getFines() { return fines; }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book b : books) {
            if (b.isAvailable()) available.add(b);
        }
        return available;
    }
}