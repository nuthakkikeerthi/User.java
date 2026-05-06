package models;

public class EBook extends Book {

    private String downloadLink;
    private String fileFormat;

    public EBook(String bookId, String title,
                 String author, String isbn,
                 String downloadLink, String fileFormat) {
        super(bookId, title, author, isbn, "EBook");
        this.downloadLink = downloadLink;
        this.fileFormat = fileFormat;
    }

    public String getDownloadLink() { return downloadLink; }
    public String getFileFormat() { return fileFormat; }

    @Override
    public String getDetails() {
        return getTitle() + " by " + getAuthor() +
                " [EBook - Format: " + fileFormat + "]";
    }
}