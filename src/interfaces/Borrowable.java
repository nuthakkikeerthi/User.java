package interfaces;

import models.Book;
import models.Student;
import models.Transaction;

public interface Borrowable {

    Transaction issueBook(Student student, Book book)
            throws Exception;

    boolean returnBook(Transaction transaction)
            throws Exception;

    double calculateFine(Transaction transaction);
}