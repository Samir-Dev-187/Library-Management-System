package model;
import service.Library;

public abstract class User {

    protected String userId;
    protected String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public abstract void issueBook(
            Library library,
            String bookId);

    public abstract void returnBook(
            Library library,
            String bookId);
}