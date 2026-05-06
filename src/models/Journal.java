package models;

public class Journal extends Book {

    private int volumeNumber;
    private int issueNumber;
    private String publishedYear;

    public Journal(String bookId, String title,
                   String author, String isbn,
                   int volumeNumber, int issueNumber,
                   String publishedYear) {
        super(bookId, title, author, isbn, "Journal");
        this.volumeNumber = volumeNumber;
        this.issueNumber = issueNumber;
        this.publishedYear = publishedYear;
    }

    public int getVolumeNumber() { return volumeNumber; }
    public int getIssueNumber() { return issueNumber; }
    public String getPublishedYear() { return publishedYear; }

    @Override
    public String getDetails() {
        return getTitle() + " by " + getAuthor() +
                " [Journal - Vol:" + volumeNumber +
                " Issue:" + issueNumber +
                " Year:" + publishedYear + "]";
    }
}