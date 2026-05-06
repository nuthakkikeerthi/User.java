package exceptions;

public class BookUnavailableException extends Exception {

    private String bookTitle;

    public BookUnavailableException(String bookTitle) {
        super("Sorry! '" + bookTitle +
                "' is currently not available. " +
                "Please try again later.");
        this.bookTitle = bookTitle;
    }

    public String getBookTitle() { return bookTitle; }
}