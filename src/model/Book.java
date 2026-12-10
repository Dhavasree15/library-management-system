package model;

public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final Integer issuedTo; // null = available, otherwise the member's id

    public Book(int id, String title, String author) {
        this(id, title, author, null);
    }

    public Book(int id, String title, String author, Integer issuedTo) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issuedTo = issuedTo;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Integer getIssuedTo() { return issuedTo; }
    public boolean isIssued() { return issuedTo != null; }

    @Override
    public String toString() {
        return id + " | " + title + " by " + author
                + " | " + (isIssued() ? "Issued to member " + issuedTo : "Available");
    }
}