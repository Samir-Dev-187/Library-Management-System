package model;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean issued;
    private int quantity;
    

    public Book(String bookId, String title, String author, boolean issued, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = issued;
        this.quantity = quantity;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void displayBook() 
    {
        System.out.println(bookId + "\t" + title + "\t" + author + "\t" + (issued ? "Issued" : "Available") + 
        "\t" + quantity);
    }
}