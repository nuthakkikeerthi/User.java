package models;

public class Book {

    private String bookId;
    private String title;
    private String author;
    private String isbn;
    private String bookType;
    private boolean isAvailable;

    public Book(String bookId, String title,
                String author, String isbn, String bookType) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.bookType = bookType;
        this.isAvailable = true;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getBookType() { return bookType; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public String getDetails() {
        return title + " by " + author + " [" + bookType + "]";
    }
}