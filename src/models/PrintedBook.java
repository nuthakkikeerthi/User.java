package models;

public class PrintedBook extends Book {

    private String shelfNumber;

    public PrintedBook(String bookId, String title,
                       String author, String isbn, String shelfNumber) {
        super(bookId, title, author, isbn, "Printed Book");
        this.shelfNumber = shelfNumber;
    }

    public String getShelfNumber() { return shelfNumber; }

    @Override
    public String getDetails() {
        return getTitle() + " by " + getAuthor() +
                " [Printed Book - Shelf: " + shelfNumber + "]";
    }
}